package com.travel360.booking.service;

import com.travel360.booking.client.NotificationClient;
import com.travel360.booking.dto.*;
import com.travel360.booking.entity.Booking;
import com.travel360.booking.entity.Inventory;
import com.travel360.booking.entity.Itinerary;
import com.travel360.booking.repository.BookingRepository;
import com.travel360.booking.repository.InventoryRepository;
import com.travel360.booking.repository.ItineraryRepository;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Slf4j
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class BookingService {

    private final BookingRepository bookingRepository;
    private final InventoryRepository inventoryRepository;
    private final ItineraryRepository itineraryRepository;
    private final NotificationClient notificationClient;

    @Transactional
    public BookingResponse create(BookingRequest req) {
        Booking booking = Booking.builder()
                .customerId(req.getCustomerId())
                .partnerId(req.getPartnerId())
                .itemType(req.getItemType())
                .date(req.getDate())
                .amount(req.getAmount())
                .status(Booking.Status.PENDING)
                .purpose(req.getPurpose() != null ? req.getPurpose() : Booking.Purpose.PERSONAL)
                .bookingCompany(req.getBookingCompany())
                .build();
        Booking saved = bookingRepository.save(booking);
        log.info("Created booking id={}", saved.getBookingId());
        return toResponse(saved);
    }

    @Transactional
    public BookingResponse update(Long id, BookingRequest req) {
        Booking b = getEntity(id);
        b.setCustomerId(req.getCustomerId());
        b.setPartnerId(req.getPartnerId());
        b.setItemType(req.getItemType());
        b.setDate(req.getDate());
        b.setAmount(req.getAmount());
        if (req.getPurpose() != null) b.setPurpose(req.getPurpose());
        b.setBookingCompany(req.getBookingCompany());
        Booking saved = bookingRepository.save(b);
        log.info("Updated booking id={}", id);
        return toResponse(saved);
    }

    public BookingResponse getById(Long id) {
        return toResponse(getEntity(id));
    }

    public Page<BookingResponse> getAll(Pageable pageable) {
        return bookingRepository.findAll(pageable).map(this::toResponse);
    }

    @Transactional
    public void delete(Long id) {
        if (!bookingRepository.existsById(id)) throw new IllegalArgumentException("Booking not found: " + id);
        bookingRepository.deleteById(id);
        log.info("Deleted booking id={}", id);
    }

    @Transactional
    @CircuitBreaker(name = "notification-service", fallbackMethod = "approveFallback")
    public BookingResponse approve(Long id) {
        Booking b = getEntity(id);
        if (b.getPurpose() != Booking.Purpose.BUSINESS) {
            throw new IllegalArgumentException("Only BUSINESS bookings require approval");
        }
        if (b.getStatus() != Booking.Status.PENDING) {
            throw new IllegalArgumentException("Only PENDING bookings can be approved (current: " + b.getStatus() + ")");
        }
        b.setStatus(Booking.Status.CONFIRMED);
        Booking saved = bookingRepository.save(b);
        autoGenerateItinerary(b);

        notificationClient.sendNotification(NotificationRequest.builder()
                .userId(b.getCustomerId())
                .message("Your booking #" + b.getBookingId() + " has been approved.")
                .category("BOOKING")
                .build());

        log.info("Approved booking id={}", id);
        return toResponse(saved);
    }

    public BookingResponse approveFallback(Long id, Exception ex) {
        log.warn("Notification failed during booking approval id={}: {}", id, ex.getMessage());
        return toResponse(getEntity(id));
    }

    @Transactional
    public BookingResponse reject(Long id, String reason) {
        Booking b = getEntity(id);
        if (b.getStatus() != Booking.Status.PENDING) {
            throw new IllegalArgumentException("Only PENDING bookings can be rejected");
        }
        b.setStatus(Booking.Status.CANCELLED);
        Booking saved = bookingRepository.save(b);
        log.info("Rejected booking id={} reason={}", id, reason);
        return toResponse(saved);
    }

    @Transactional
    @CircuitBreaker(name = "notification-service", fallbackMethod = "cancelFallback")
    public BookingResponse cancel(Long id) {
        Booking b = getEntity(id);
        if (b.getStatus() != Booking.Status.PENDING && b.getStatus() != Booking.Status.CONFIRMED) {
            throw new IllegalArgumentException("Cannot cancel booking in status: " + b.getStatus());
        }
        b.setStatus(Booking.Status.CANCELLED);
        Booking saved = bookingRepository.save(b);

        restoreInventory(b);

        notificationClient.sendNotification(NotificationRequest.builder()
                .userId(b.getCustomerId())
                .message("Your booking #" + b.getBookingId() + " has been cancelled. Refund will be processed.")
                .category("BOOKING")
                .build());

        log.info("Cancelled booking id={}", id);
        return toResponse(saved);
    }

    public BookingResponse cancelFallback(Long id, Exception ex) {
        log.warn("Notification failed during cancel id={}: {}", id, ex.getMessage());
        return toResponse(getEntity(id));
    }

    private void restoreInventory(Booking booking) {
        inventoryRepository.findByPartnerIdAndItemType(booking.getPartnerId(), booking.getItemType())
                .stream().findFirst().ifPresent(inv -> {
                    inv.setAvailability(inv.getAvailability() + 1);
                    if (inv.getStatus() == Inventory.Status.SOLD_OUT) {
                        inv.setStatus(Inventory.Status.AVAILABLE);
                    }
                    inventoryRepository.save(inv);
                });
    }

    private void autoGenerateItinerary(Booking booking) {
        itineraryRepository.findActiveForCustomerAndDate(booking.getCustomerId(), booking.getDate())
                .ifPresentOrElse(it -> {
                    it.setBookings(it.getBookings() + "," + booking.getBookingId());
                    if (booking.getDate().isBefore(it.getStartDate())) it.setStartDate(booking.getDate());
                    if (booking.getDate().isAfter(it.getEndDate())) it.setEndDate(booking.getDate());
                    itineraryRepository.save(it);
                    log.info("Appended booking {} to itinerary {}", booking.getBookingId(), it.getItineraryId());
                }, () -> {
                    Itinerary it = Itinerary.builder()
                            .customerId(booking.getCustomerId())
                            .bookings(String.valueOf(booking.getBookingId()))
                            .startDate(booking.getDate())
                            .endDate(booking.getDate().plusDays(1))
                            .status(Itinerary.Status.CONFIRMED)
                            .build();
                    itineraryRepository.save(it);
                    log.info("Created itinerary for booking {}", booking.getBookingId());
                });
    }

    private Booking getEntity(Long id) {
        return bookingRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Booking not found: " + id));
    }

    private BookingResponse toResponse(Booking b) {
        return BookingResponse.builder()
                .bookingId(b.getBookingId())
                .customerId(b.getCustomerId())
                .partnerId(b.getPartnerId())
                .itemType(b.getItemType())
                .date(b.getDate())
                .status(b.getStatus().name())
                .amount(b.getAmount())
                .purpose(b.getPurpose().name())
                .bookingCompany(b.getBookingCompany())
                .createdAt(b.getCreatedAt())
                .build();
    }
}
