package com.example.travel360.dto.response;

import com.example.travel360.entity.Invoice;
import java.math.BigDecimal;
import java.time.LocalDate;

public class InvoiceResponse {
    private Long invoiceId;
    private Long bookingId;
    private BigDecimal amount;
    private LocalDate date;
    private Invoice.Status status;

    public InvoiceResponse() {}

    public InvoiceResponse(Long invoiceId, Long bookingId, BigDecimal amount, LocalDate date, Invoice.Status status) {
        this.invoiceId = invoiceId;
        this.bookingId = bookingId;
        this.amount = amount;
        this.date = date;
        this.status = status;
    }

    public Long getInvoiceId() { return invoiceId; }
    public void setInvoiceId(Long invoiceId) { this.invoiceId = invoiceId; }
    public Long getBookingId() { return bookingId; }
    public void setBookingId(Long bookingId) { this.bookingId = bookingId; }
    public BigDecimal getAmount() { return amount; }
    public void setAmount(BigDecimal amount) { this.amount = amount; }
    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }
    public Invoice.Status getStatus() { return status; }
    public void setStatus(Invoice.Status status) { this.status = status; }
}
