package com.example.travel360.mapper;

import com.example.travel360.dto.request.PaymentRequest;
import com.example.travel360.dto.response.PaymentResponse;
import com.example.travel360.entity.Invoice;
import com.example.travel360.entity.Payment;
import com.example.travel360.exception.ResourceNotFoundException;
import com.example.travel360.repository.InvoiceRepository;
import org.springframework.stereotype.Component;

@Component
public class PaymentMapper {

    private final InvoiceRepository invoiceRepo;

    public PaymentMapper(InvoiceRepository invoiceRepo) {
        this.invoiceRepo = invoiceRepo;
    }

    public Payment toEntity(PaymentRequest r) {
        Payment p = new Payment();
        copyToEntity(r, p);
        return p;
    }

    public void copyToEntity(PaymentRequest r, Payment p) {
        Invoice invoice = invoiceRepo.findById(r.getInvoiceId())
                .orElseThrow(() -> new ResourceNotFoundException("Invoice", "id", r.getInvoiceId()));
        p.setInvoice(invoice);
        p.setAmount(r.getAmount());
        p.setDate(r.getDate());
        p.setMethod(r.getMethod());
        p.setStatus(r.getStatus());
    }

    public PaymentResponse toResponse(Payment p) {
        return new PaymentResponse(p.getPaymentId(), p.getInvoice().getInvoiceId(), p.getAmount(),
                p.getDate(), p.getMethod(), p.getStatus());
    }
}
