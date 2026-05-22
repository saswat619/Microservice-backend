package com.travel360.payment.service;

import com.travel360.payment.dto.InvoiceRequest;
import com.travel360.payment.dto.InvoiceResponse;
import com.travel360.payment.entity.Invoice;
import com.travel360.payment.repository.InvoiceRepository;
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
public class InvoiceService {

    private final InvoiceRepository invoiceRepository;

    @Transactional
    public InvoiceResponse create(InvoiceRequest req) {
        Invoice invoice = Invoice.builder()
                .bookingId(req.getBookingId())
                .amount(req.getAmount())
                .date(req.getDate())
                .status(Invoice.Status.PENDING)
                .build();
        Invoice saved = invoiceRepository.save(invoice);
        log.info("Created invoice id={}", saved.getInvoiceId());
        return toResponse(saved);
    }

    @Transactional
    public InvoiceResponse update(Long id, InvoiceRequest req) {
        Invoice inv = getEntity(id);
        inv.setBookingId(req.getBookingId());
        inv.setAmount(req.getAmount());
        inv.setDate(req.getDate());
        Invoice saved = invoiceRepository.save(inv);
        log.info("Updated invoice id={}", id);
        return toResponse(saved);
    }

    public InvoiceResponse getById(Long id) {
        return toResponse(getEntity(id));
    }

    public Page<InvoiceResponse> getAll(Pageable pageable) {
        return invoiceRepository.findAll(pageable).map(this::toResponse);
    }

    @Transactional
    public void delete(Long id) {
        if (!invoiceRepository.existsById(id)) throw new IllegalArgumentException("Invoice not found: " + id);
        invoiceRepository.deleteById(id);
        log.info("Deleted invoice id={}", id);
    }

    private Invoice getEntity(Long id) {
        return invoiceRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invoice not found: " + id));
    }

    private InvoiceResponse toResponse(Invoice i) {
        return InvoiceResponse.builder()
                .invoiceId(i.getInvoiceId())
                .bookingId(i.getBookingId())
                .amount(i.getAmount())
                .date(i.getDate())
                .status(i.getStatus().name())
                .build();
    }
}
