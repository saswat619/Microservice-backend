package com.example.travel360.dto.response;

import com.example.travel360.entity.Payment;
import java.math.BigDecimal;
import java.time.LocalDate;

public class PaymentResponse {
    private Long paymentId;
    private Long invoiceId;
    private BigDecimal amount;
    private LocalDate date;
    private Payment.Method method;
    private Payment.Status status;

    public PaymentResponse() {}

    public PaymentResponse(Long paymentId, Long invoiceId, BigDecimal amount, LocalDate date,
                           Payment.Method method, Payment.Status status) {
        this.paymentId = paymentId;
        this.invoiceId = invoiceId;
        this.amount = amount;
        this.date = date;
        this.method = method;
        this.status = status;
    }

    public Long getPaymentId() { return paymentId; }
    public void setPaymentId(Long paymentId) { this.paymentId = paymentId; }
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
