package com.travel360.payment.service;

import com.travel360.payment.client.BookingClient;
import com.travel360.payment.dto.PaymentRequest;
import com.travel360.payment.dto.PaymentResponse;
import com.travel360.payment.entity.Invoice;
import com.travel360.payment.entity.Payment;
import com.travel360.payment.repository.InvoiceRepository;
import com.travel360.payment.repository.PaymentRepository;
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
public class PaymentService {

    private final PaymentRepository paymentRepository;
    private final InvoiceRepository invoiceRepository;
    private final BookingClient bookingClient;

    @Transactional
    public PaymentResponse create(PaymentRequest req) {
        Invoice invoice = invoiceRepository.findById(req.getInvoiceId())
                .orElseThrow(() -> new IllegalArgumentException("Invoice not found: " + req.getInvoiceId()));
        Payment payment = Payment.builder()
                .invoice(invoice)
                .amount(req.getAmount())
                .date(req.getDate())
                .method(req.getMethod())
                .status(Payment.Status.INITIATED)
                .build();
        Payment saved = paymentRepository.save(payment);
        log.info("Created payment id={}", saved.getPaymentId());
        return toResponse(saved);
    }

    @Transactional
    public PaymentResponse update(Long id, PaymentRequest req) {
        Payment p = getEntity(id);
        Invoice invoice = invoiceRepository.findById(req.getInvoiceId())
                .orElseThrow(() -> new IllegalArgumentException("Invoice not found: " + req.getInvoiceId()));
        p.setInvoice(invoice);
        p.setAmount(req.getAmount());
        p.setDate(req.getDate());
        p.setMethod(req.getMethod());
        Payment saved = paymentRepository.save(p);
        log.info("Updated payment id={}", id);
        return toResponse(saved);
    }

    public PaymentResponse getById(Long id) {
        return toResponse(getEntity(id));
    }

    public Page<PaymentResponse> getAll(Pageable pageable) {
        return paymentRepository.findAll(pageable).map(this::toResponse);
    }

    @Transactional
    public void delete(Long id) {
        if (!paymentRepository.existsById(id)) throw new IllegalArgumentException("Payment not found: " + id);
        paymentRepository.deleteById(id);
        log.info("Deleted payment id={}", id);
    }

    @Transactional
    @CircuitBreaker(name = "booking-service", fallbackMethod = "refundFallback")
    public PaymentResponse refund(Long id) {
        Payment p = getEntity(id);
        switch (p.getStatus()) {
            case INITIATED -> throw new IllegalArgumentException("Cannot refund a payment that hasn't completed");
            case FAILED -> throw new IllegalArgumentException("Cannot refund a failed payment");
            case REFUNDED -> throw new IllegalArgumentException("Payment already refunded");
            case SUCCESS -> {} // proceed
        }
        p.setStatus(Payment.Status.REFUNDED);
        p = paymentRepository.save(p);

        Invoice inv = p.getInvoice();
        inv.setStatus(Invoice.Status.REFUNDED);
        invoiceRepository.save(inv);

        bookingClient.cancelBooking(inv.getBookingId());

        log.info("Payment {} refunded, invoice {} status=REFUNDED", id, inv.getInvoiceId());
        return toResponse(p);
    }

    public PaymentResponse refundFallback(Long id, Exception ex) {
        log.warn("Booking service unavailable during refund id={}: {}", id, ex.getMessage());
        return toResponse(getEntity(id));
    }

    private Payment getEntity(Long id) {
        return paymentRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Payment not found: " + id));
    }

    private PaymentResponse toResponse(Payment p) {
        return PaymentResponse.builder()
                .paymentId(p.getPaymentId())
                .invoiceId(p.getInvoice().getInvoiceId())
                .amount(p.getAmount())
                .date(p.getDate())
                .method(p.getMethod().name())
                .status(p.getStatus().name())
                .build();
    }
}
