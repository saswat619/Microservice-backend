package com.example.travel360.dto.request;

import com.example.travel360.entity.Payment;
import jakarta.validation.constraints.*;

import java.math.BigDecimal;
import java.time.LocalDate;

public class PaymentRequest {

    @NotNull(message = "invoiceId is required")
    private Long invoiceId;

    @NotNull(message = "amount is required")
    @DecimalMin(value = "0.00", inclusive = true)
    private BigDecimal amount;

    @NotNull(message = "date is required")
    private LocalDate date;

    @NotNull(message = "method is required")
    private Payment.Method method;

    @NotNull(message = "status is required")
    private Payment.Status status;

    public PaymentRequest() {}

    public Long getInvoiceId() { return invoiceId; }
    public void setInvoiceId(Long invoiceId) { this.invoiceId = invoiceId; }
    public BigDecimal getAmount() { return amount; }
    public void setAmount(BigDecimal amount) { this.amount = amount; }
    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }
    public Payment.Method getMethod() { return method; }
    public void setMethod(Payment.Method method) { this.method = method; }
    public Payment.Status getStatus() { return status; }
    public void setStatus(Payment.Status status) { this.status = status; }
}
