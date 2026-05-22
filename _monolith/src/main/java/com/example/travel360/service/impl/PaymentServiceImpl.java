package com.example.travel360.service.impl;

import com.example.travel360.dto.request.PaymentRequest;
import com.example.travel360.dto.response.PaymentResponse;
import com.example.travel360.entity.Booking;
import com.example.travel360.entity.Invoice;
import com.example.travel360.entity.Payment;
import com.example.travel360.exception.BadRequestException;
import com.example.travel360.exception.ResourceNotFoundException;
import com.example.travel360.mapper.PaymentMapper;
import com.example.travel360.repository.BookingRepository;
import com.example.travel360.repository.InvoiceRepository;
import com.example.travel360.repository.PaymentRepository;
import com.example.travel360.service.AuditLogService;
import com.example.travel360.service.PaymentService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.stereotype.Service;

@Service
@Transactional(readOnly = true)
public class PaymentServiceImpl implements PaymentService {

    private static final Logger log = LoggerFactory.getLogger(PaymentServiceImpl.class);
    private final PaymentRepository repo;
    private final PaymentMapper mapper;
    private final InvoiceRepository invoiceRepo;
    private final BookingRepository bookingRepo;
    private final AuditLogService auditLogService;

    public PaymentServiceImpl(PaymentRepository repo, PaymentMapper mapper,
                              InvoiceRepository invoiceRepo, BookingRepository bookingRepo,
                              AuditLogService auditLogService) {
        this.repo = repo;
        this.mapper = mapper;
        this.invoiceRepo = invoiceRepo;
        this.bookingRepo = bookingRepo;
        this.auditLogService = auditLogService;
    }

    @Transactional
    @Override
    public PaymentResponse create(PaymentRequest req) {
        Payment saved = repo.save(mapper.toEntity(req));
        log.info("Created payment id={}", saved.getPaymentId());
        return mapper.toResponse(saved);
    }

    @Transactional
    @Override
    public PaymentResponse update(Long id, PaymentRequest req) {
        Payment p = repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Payment", "id", id));
        mapper.copyToEntity(req, p);
        Payment saved = repo.save(p);
        log.info("Updated payment id={}", id);
        return mapper.toResponse(saved);
    }

    @Override
    public PaymentResponse getById(Long id) {
        Payment p = repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Payment", "id", id));
        return mapper.toResponse(p);
    }

    @Override
    public Page<PaymentResponse> getAll(Pageable pageable) {
        return repo.findAll(pageable).map(mapper::toResponse);
    }

    @Transactional
    @Override
    public void delete(Long id) {
        if (!repo.existsById(id)) throw new ResourceNotFoundException("Payment", "id", id);
        repo.deleteById(id);
        log.info("Deleted payment id={}", id);
    }

    @Transactional
    @Override
    public PaymentResponse refund(Long id) {
        Payment p = repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Payment", "id", id));
        switch (p.getStatus()) {
            case INITIATED -> throw new BadRequestException("Cannot refund a payment that hasn't completed");
            case FAILED -> throw new BadRequestException("Cannot refund a failed payment — nothing was charged");
            case REFUNDED -> throw new BadRequestException("Payment is already refunded");
            case SUCCESS -> {} // valid - proceed
        }
        p.setStatus(Payment.Status.REFUNDED);
        p = repo.save(p);

        Invoice inv = p.getInvoice();
        inv.setStatus(Invoice.Status.REFUNDED);
        invoiceRepo.save(inv);

        // Also cancel the related booking
        Booking booking = inv.getBooking();
        if (booking != null && booking.getStatus() != Booking.Status.CANCELLED) {
            booking.setStatus(Booking.Status.CANCELLED);
            bookingRepo.save(booking);
        }

        log.info("Payment {} refunded, invoice {} status=REFUNDED", id, inv.getInvoiceId());
        auditLogService.log(inv.getBooking().getCustomer().getUserId(), "PAYMENT_REFUNDED");
        return mapper.toResponse(p);
    }
}
