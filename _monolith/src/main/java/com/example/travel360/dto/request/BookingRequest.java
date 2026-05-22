package com.example.travel360.dto.request;

import com.example.travel360.entity.Booking;
import jakarta.validation.constraints.*;

import java.math.BigDecimal;
import java.time.LocalDate;

public class BookingRequest {

    @NotNull(message = "customerId is required")
    private Long customerId;

    @NotNull(message = "partnerId is required")
    private Long partnerId;

    @NotBlank(message = "itemType is required")
    @Size(max = 50)
    private String itemType;

    @NotNull(message = "date is required")
    private LocalDate date;

    @NotNull(message = "status is required")
    private Booking.Status status;

    @NotNull(message = "amount is required")
    @DecimalMin(value = "0.00", inclusive = true, message = "amount cannot be negative")
    private BigDecimal amount;

    public BookingRequest() {}

    public Long getCustomerId() { return customerId; }
    public void setCustomerId(Long customerId) { this.customerId = customerId; }
    public Long getPartnerId() { return partnerId; }
    public void setPartnerId(Long partnerId) { this.partnerId = partnerId; }
    public String getItemType() { return itemType; }
    public void setItemType(String itemType) { this.itemType = itemType; }
    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }
    public Booking.Status getStatus() { return status; }
    public void setStatus(Booking.Status status) { this.status = status; }
    public BigDecimal getAmount() { return amount; }
    public void setAmount(BigDecimal amount) { this.amount = amount; }
}
