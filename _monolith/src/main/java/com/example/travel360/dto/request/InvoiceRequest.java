package com.example.travel360.dto.request;

import com.example.travel360.entity.Invoice;
import jakarta.validation.constraints.*;

import java.math.BigDecimal;
import java.time.LocalDate;

public class InvoiceRequest {

    @NotNull(message = "bookingId is required")
    private Long bookingId;

    @NotNull(message = "amount is required")
    @DecimalMin(value = "0.00", inclusive = true)
    private BigDecimal amount;

    @NotNull(message = "date is required")
    private LocalDate date;

    @NotNull(message = "status is required")
    private Invoice.Status status;

    public InvoiceRequest() {}

    public Long getBookingId() { return bookingId; }
    public void setBookingId(Long bookingId) { this.bookingId = bookingId; }
    public BigDecimal getAmount() { return amount; }
    public void setAmount(BigDecimal amount) { this.amount = amount; }
    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }
    public Invoice.Status getStatus() { return status; }
    public void setStatus(Invoice.Status status) { this.status = status; }
}
