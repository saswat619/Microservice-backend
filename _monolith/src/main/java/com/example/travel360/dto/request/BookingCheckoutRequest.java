package com.example.travel360.dto.request;

import com.example.travel360.entity.BookingPurpose;
import com.example.travel360.entity.Payment;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;
import java.time.LocalDate;

public class BookingCheckoutRequest {

    @NotNull(message = "inventoryId is required")
    private Long inventoryId;

    @NotNull(message = "travelDate is required")
    private LocalDate travelDate;

    @NotBlank(message = "travelerName is required")
    private String travelerName;

    @NotBlank(message = "travelerEmail is required")
    private String travelerEmail;

    @NotNull @Positive
    private BigDecimal amount;

    @NotNull(message = "paymentMethod is required")
    private Payment.Method paymentMethod;

    private BookingPurpose purpose;

    public BookingCheckoutRequest() {}

    public Long getInventoryId() { return inventoryId; }
    public void setInventoryId(Long inventoryId) { this.inventoryId = inventoryId; }
    public LocalDate getTravelDate() { return travelDate; }
    public void setTravelDate(LocalDate travelDate) { this.travelDate = travelDate; }
    public String getTravelerName() { return travelerName; }
    public void setTravelerName(String travelerName) { this.travelerName = travelerName; }
    public String getTravelerEmail() { return travelerEmail; }
    public void setTravelerEmail(String travelerEmail) { this.travelerEmail = travelerEmail; }
    public BigDecimal getAmount() { return amount; }
    public void setAmount(BigDecimal amount) { this.amount = amount; }
    public Payment.Method getPaymentMethod() { return paymentMethod; }
    public void setPaymentMethod(Payment.Method paymentMethod) { this.paymentMethod = paymentMethod; }
    public BookingPurpose getPurpose() { return purpose; }
    public void setPurpose(BookingPurpose purpose) { this.purpose = purpose; }
}

