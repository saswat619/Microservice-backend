package com.example.travel360.service.impl;

import com.example.travel360.dto.request.BookingCheckoutRequest;
import com.example.travel360.dto.response.BookingCheckoutResponse;
import com.example.travel360.entity.*;
import com.example.travel360.exception.BadRequestException;
import com.example.travel360.exception.ResourceNotFoundException;
import com.example.travel360.repository.*;
import com.example.travel360.service.AuditLogService;
import com.example.travel360.service.CheckoutService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Optional;

@Service
@Transactional(readOnly = true)
public class CheckoutServiceImpl implements CheckoutService {

    private static final Logger log = LoggerFactory.getLogger(CheckoutServiceImpl.class);

    private final UserRepository userRepo;
    private final InventoryRepository inventoryRepo;
    private final BookingRepository bookingRepo;
    private final ReservationRepository reservationRepo;
    private final InvoiceRepository invoiceRepo;
    private final PaymentRepository paymentRepo;
    private final NotificationRepository notificationRepo;
    private final ItineraryRepository itineraryRepo;
    private final SettlementRepository settlementRepo;
    private final AuditLogService auditLogService;

    public CheckoutServiceImpl(UserRepository userRepo, InventoryRepository inventoryRepo,
                               BookingRepository bookingRepo, ReservationRepository reservationRepo,
                               InvoiceRepository invoiceRepo, PaymentRepository paymentRepo,
                               NotificationRepository notificationRepo, ItineraryRepository itineraryRepo,
                               SettlementRepository settlementRepo, AuditLogService auditLogService) {
        this.userRepo = userRepo;
        this.inventoryRepo = inventoryRepo;
        this.bookingRepo = bookingRepo;
        this.reservationRepo = reservationRepo;
        this.invoiceRepo = invoiceRepo;
        this.paymentRepo = paymentRepo;
        this.notificationRepo = notificationRepo;
        this.itineraryRepo = itineraryRepo;
        this.settlementRepo = settlementRepo;
        this.auditLogService = auditLogService;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public BookingCheckoutResponse checkout(BookingCheckoutRequest req, String userEmail) {
        // 1. Resolve user
        User customer = userRepo.findByEmail(userEmail)
                .orElseThrow(() -> new ResourceNotFoundException("User", "email", userEmail));

        // 2. Load inventory, check availability
        Inventory inventory = inventoryRepo.findById(req.getInventoryId())
                .orElseThrow(() -> new ResourceNotFoundException("Inventory", "id", req.getInventoryId()));
        if (inventory.getAvailability() <= 0) {
            throw new BadRequestException("Inventory is sold out (availability = 0)");
        }

        Partner partner = inventory.getPartner();

        // 3. Create Booking
        Booking booking = new Booking();
        booking.setCustomer(customer);
        booking.setPartner(partner);
        booking.setItemType(inventory.getItemType());
        booking.setDate(req.getTravelDate());
        booking.setAmount(req.getAmount());

        // Purpose-based status: BUSINESS requires approval
        BookingPurpose purpose = req.getPurpose() != null ? req.getPurpose() : BookingPurpose.PERSONAL;
        booking.setPurpose(purpose);
        if (purpose == BookingPurpose.BUSINESS) {
            booking.setStatus(Booking.Status.PENDING);
            // Set company name from user profile
            booking.setBookingCompany(customer.getCompanyName());
        } else {
            booking.setStatus(Booking.Status.CONFIRMED);
        }
        booking = bookingRepo.save(booking);

        // 4. Create Reservation
        Reservation reservation = new Reservation();
        reservation.setBooking(booking);
        reservation.setDetails("Booking for " + req.getTravelerName() + " - " + inventory.getItemType());
        reservation.setStartDate(req.getTravelDate());
        reservation.setEndDate(req.getTravelDate().plusDays(1));
        reservation.setStatus(Reservation.Status.ACTIVE);
        reservation = reservationRepo.save(reservation);

        // 5. Create Invoice
        Invoice invoice = new Invoice();
        invoice.setBooking(booking);
        invoice.setAmount(req.getAmount());
        invoice.setDate(LocalDate.now());
        if (purpose == BookingPurpose.BUSINESS) {
            invoice.setStatus(Invoice.Status.PENDING); // Business: wait for approval then finance marks paid
        } else {
            invoice.setStatus(Invoice.Status.PAID);
        }
        invoice = invoiceRepo.save(invoice);

        // 6. Create Payment (only for PERSONAL — immediate payment)
        Payment payment = null;
        if (purpose != BookingPurpose.BUSINESS) {
            payment = new Payment();
            payment.setInvoice(invoice);
            payment.setAmount(req.getAmount());
            payment.setDate(LocalDate.now());
            payment.setMethod(req.getPaymentMethod());
            payment.setStatus(Payment.Status.SUCCESS);
            payment = paymentRepo.save(payment);

            // Auto-create Settlement
            Settlement settlement = new Settlement();
            settlement.setPartner(partner);
            settlement.setAmount(req.getAmount().multiply(new BigDecimal("0.90")).setScale(2, RoundingMode.HALF_UP));
            settlement.setDate(LocalDate.now());
            settlement.setStatus(Settlement.Status.PENDING);
            settlementRepo.save(settlement);
        }

        // 7. Decrement inventory availability
        inventory.setAvailability(inventory.getAvailability() - 1);
        if (inventory.getAvailability() == 0) {
            inventory.setStatus(Inventory.Status.SOLD_OUT);
        }
        inventoryRepo.save(inventory);

        // 8. Create Notification
        Notification notification = new Notification();
        notification.setUser(customer);
        String msg = purpose == BookingPurpose.BUSINESS
                ? "Booking #" + booking.getBookingId() + " submitted for approval (travel date: " + req.getTravelDate() + ")"
                : "Booking #" + booking.getBookingId() + " confirmed for " + req.getTravelDate();
        notification.setMessage(msg);
        notification.setCategory(Notification.Category.BOOKING);
        notification.setStatus(Notification.Status.UNREAD);
        notification.setCreatedDate(LocalDateTime.now());
        notificationRepo.save(notification);

        // 9. Auto-generate Itinerary for PERSONAL (CONFIRMED) bookings
        if (booking.getStatus() == Booking.Status.CONFIRMED) {
            autoGenerateItinerary(customer, booking);
        }

        // 10. Audit log
        auditLogService.log(customer.getUserId(), "BOOKING_CREATED");

        log.info("Checkout complete: bookingId={} userId={} amount={} purpose={}", booking.getBookingId(), customer.getUserId(), req.getAmount(), purpose);

        // 11. Return response
        return new BookingCheckoutResponse(
                booking.getBookingId(),
                reservation.getReservationId(),
                invoice.getInvoiceId(),
                payment != null ? payment.getPaymentId() : null,
                booking.getStatus().name()
        );
    }

    private void autoGenerateItinerary(User customer, Booking booking) {
        // Find existing CONFIRMED itinerary where booking date falls within range
        Optional<Itinerary> existing = itineraryRepo.findActiveForCustomerAndDate(
                customer.getUserId(), booking.getDate());
        if (existing.isPresent()) {
            Itinerary it = existing.get();
            String bookings = it.getBookings();
            it.setBookings(bookings + "," + booking.getBookingId());
            // Expand date range if needed
            if (booking.getDate().isBefore(it.getStartDate())) {
                it.setStartDate(booking.getDate());
            }
            if (booking.getDate().isAfter(it.getEndDate())) {
                it.setEndDate(booking.getDate());
            }
            itineraryRepo.save(it);
            log.info("Appended booking {} to itinerary {}", booking.getBookingId(), it.getItineraryId());
        } else {
            Itinerary it = new Itinerary();
            it.setCustomer(customer);
            it.setBookings(String.valueOf(booking.getBookingId()));
            it.setStartDate(booking.getDate());
            it.setEndDate(booking.getDate().plusDays(1));
            it.setStatus(Itinerary.Status.CONFIRMED);
            itineraryRepo.save(it);
            log.info("Created new itinerary for booking {}", booking.getBookingId());
        }
    }
}
