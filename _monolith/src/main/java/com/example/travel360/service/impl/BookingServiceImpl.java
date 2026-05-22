package com.example.travel360.service.impl;

import com.example.travel360.dto.request.BookingRequest;
import com.example.travel360.dto.response.BookingResponse;
import com.example.travel360.entity.*;
import com.example.travel360.exception.BadRequestException;
import com.example.travel360.exception.ResourceNotFoundException;
import com.example.travel360.mapper.BookingMapper;
import com.example.travel360.repository.*;
import com.example.travel360.service.AuditLogService;
import com.example.travel360.service.BookingService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Optional;

@Service
@Transactional(readOnly = true)
public class BookingServiceImpl implements BookingService {

    private static final Logger log = LoggerFactory.getLogger(BookingServiceImpl.class);
    private final BookingRepository repo;
    private final BookingMapper mapper;
    private final AuditLogService auditLogService;
    private final ItineraryRepository itineraryRepo;
    private final InvoiceRepository invoiceRepo;
    private final PaymentRepository paymentRepo;
    private final InventoryRepository inventoryRepo;
    private final NotificationRepository notificationRepo;

    public BookingServiceImpl(BookingRepository repo, BookingMapper mapper,
                              AuditLogService auditLogService, ItineraryRepository itineraryRepo,
                              InvoiceRepository invoiceRepo, PaymentRepository paymentRepo,
                              InventoryRepository inventoryRepo, NotificationRepository notificationRepo) {
        this.repo = repo;
        this.mapper = mapper;
        this.auditLogService = auditLogService;
        this.itineraryRepo = itineraryRepo;
        this.invoiceRepo = invoiceRepo;
        this.paymentRepo = paymentRepo;
        this.inventoryRepo = inventoryRepo;
        this.notificationRepo = notificationRepo;
    }

    @Transactional
    @Override
    public BookingResponse create(BookingRequest req) {
        Booking saved = repo.save(mapper.toEntity(req));
        log.info("Created booking id={}", saved.getBookingId());
        return mapper.toResponse(saved);
    }

    @Transactional
    @Override
    public BookingResponse update(Long id, BookingRequest req) {
        Booking b = repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Booking", "id", id));
        mapper.copyToEntity(req, b);
        Booking saved = repo.save(b);
        log.info("Updated booking id={}", id);
        return mapper.toResponse(saved);
    }

    @Override
    public BookingResponse getById(Long id) {
        Booking b = repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Booking", "id", id));
        return mapper.toResponse(b);
    }

    @Override
    public Page<BookingResponse> getAll(Pageable pageable) {
        return repo.findAll(pageable).map(mapper::toResponse);
    }

    @Transactional
    @Override
    public void delete(Long id) {
        if (!repo.existsById(id)) throw new ResourceNotFoundException("Booking", "id", id);
        repo.deleteById(id);
        log.info("Deleted booking id={}", id);
    }

    @Transactional
    @Override
    public BookingResponse approve(Long id) {
        Booking b = repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Booking", "id", id));
        if (b.getPurpose() != BookingPurpose.BUSINESS) {
            throw new BadRequestException("Only business bookings require approval");
        }
        switch (b.getStatus()) {
            case CONFIRMED -> throw new BadRequestException("Booking is already approved");
            case CANCELLED -> throw new BadRequestException("Cannot approve a cancelled booking");
            case COMPLETED -> throw new BadRequestException("Cannot approve a completed booking");
            case PENDING -> {} // valid - proceed
        }
        b.setStatus(Booking.Status.CONFIRMED);
        Booking saved = repo.save(b);
        log.info("Approved booking id={}", id);

        // Auto-generate itinerary on approval
        autoGenerateItinerary(b);

        auditLogService.log(b.getCustomer().getUserId(), "BOOKING_APPROVED");
        return mapper.toResponse(saved);
    }

    @Transactional
    @Override
    public BookingResponse reject(Long id, String reason) {
        Booking b = repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Booking", "id", id));
        if (b.getStatus() != Booking.Status.PENDING) {
            throw new BadRequestException("Only PENDING bookings can be rejected (current: " + b.getStatus() + ")");
        }
        b.setStatus(Booking.Status.CANCELLED);
        Booking saved = repo.save(b);
        log.info("Rejected booking id={} reason={}", id, reason);
        auditLogService.log(b.getCustomer().getUserId(), "BOOKING_REJECTED");
        return mapper.toResponse(saved);
    }

    @Transactional
    @Override
    public BookingResponse cancel(Long id, String userEmail) {
        Booking b = repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Booking", "id", id));
        if (b.getStatus() != Booking.Status.PENDING && b.getStatus() != Booking.Status.CONFIRMED) {
            throw new BadRequestException("Only PENDING or CONFIRMED bookings can be cancelled (current: " + b.getStatus() + ")");
        }

        b.setStatus(Booking.Status.CANCELLED);
        repo.save(b);

        // Refund related invoice/payment if exists
        Optional<Invoice> invoiceOpt = invoiceRepo.findByBookingBookingId(b.getBookingId());
        if (invoiceOpt.isPresent()) {
            Invoice inv = invoiceOpt.get();
            if (inv.getStatus() == Invoice.Status.PAID) {
                inv.setStatus(Invoice.Status.REFUNDED);
                invoiceRepo.save(inv);
            }
            Optional<Payment> paymentOpt = paymentRepo.findByInvoiceInvoiceId(inv.getInvoiceId());
            if (paymentOpt.isPresent()) {
                Payment p = paymentOpt.get();
                if (p.getStatus() == Payment.Status.SUCCESS) {
                    p.setStatus(Payment.Status.REFUNDED);
                    paymentRepo.save(p);
                }
            }
        }

        // Restore inventory
        if (b.getPartner() != null) {
            // Find inventory by partner + itemType (best effort)
            // In production, booking would have inventoryId — for now increment partner's first matching inventory
            inventoryRepo.findAll().stream()
                    .filter(i -> i.getPartner().getPartnerId().equals(b.getPartner().getPartnerId())
                            && i.getItemType().equals(b.getItemType()))
                    .findFirst()
                    .ifPresent(inv -> {
                        inv.setAvailability(inv.getAvailability() + 1);
                        if (inv.getStatus() == Inventory.Status.SOLD_OUT) {
                            inv.setStatus(Inventory.Status.AVAILABLE);
                        }
                        inventoryRepo.save(inv);
                    });
        }

        // Create notification
        Notification notification = new Notification();
        notification.setUser(b.getCustomer());
        notification.setMessage("Your booking #" + b.getBookingId() + " has been cancelled. Refund of ₹" +
                b.getAmount().toPlainString() + " will be credited within 5-7 business days.");
        notification.setCategory(Notification.Category.BOOKING);
        notification.setStatus(Notification.Status.UNREAD);
        notification.setCreatedDate(LocalDateTime.now());
        notificationRepo.save(notification);

        log.info("Cancelled booking id={} by user={}", id, userEmail);
        auditLogService.log(b.getCustomer().getUserId(), "BOOKING_CANCELLED");
        return mapper.toResponse(b);
    }

    private void autoGenerateItinerary(Booking booking) {
        Optional<Itinerary> existing = itineraryRepo.findActiveForCustomerAndDate(
                booking.getCustomer().getUserId(), booking.getDate());
        if (existing.isPresent()) {
            Itinerary it = existing.get();
            it.setBookings(it.getBookings() + "," + booking.getBookingId());
            if (booking.getDate().isBefore(it.getStartDate())) it.setStartDate(booking.getDate());
            if (booking.getDate().isAfter(it.getEndDate())) it.setEndDate(booking.getDate());
            itineraryRepo.save(it);
            log.info("Appended booking {} to itinerary {}", booking.getBookingId(), it.getItineraryId());
        } else {
            Itinerary it = new Itinerary();
            it.setCustomer(booking.getCustomer());
            it.setBookings(String.valueOf(booking.getBookingId()));
            it.setStartDate(booking.getDate());
            it.setEndDate(booking.getDate().plusDays(1));
            it.setStatus(Itinerary.Status.CONFIRMED);
            itineraryRepo.save(it);
            log.info("Created new itinerary for approved booking {}", booking.getBookingId());
        }
    }
}
