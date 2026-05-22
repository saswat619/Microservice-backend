package com.example.travel360.dto.response;

import com.example.travel360.entity.Booking;
import com.example.travel360.entity.BookingPurpose;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

public class BookingResponse {
    private Long bookingId;
    private Long customerId;
    private Long partnerId;
    private String itemType;
    private LocalDate date;
    private Booking.Status status;
    private BigDecimal amount;
    private BookingPurpose purpose;
    private String createdBy;
    private LocalDateTime createdAt;
    private String bookingCompany;
    private Long agentCustomerId;

    public BookingResponse() {}

    public BookingResponse(Long bookingId, Long customerId, Long partnerId, String itemType,
                           LocalDate date, Booking.Status status, BigDecimal amount) {
        this.bookingId = bookingId;
        this.customerId = customerId;
        this.partnerId = partnerId;
        this.itemType = itemType;
        this.date = date;
        this.status = status;
        this.amount = amount;
    }

    public Long getBookingId() { return bookingId; }
    public void setBookingId(Long bookingId) { this.bookingId = bookingId; }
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
    public BookingPurpose getPurpose() { return purpose; }
    public void setPurpose(BookingPurpose purpose) { this.purpose = purpose; }
    public String getCreatedBy() { return createdBy; }
    public void setCreatedBy(String createdBy) { this.createdBy = createdBy; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
    public String getBookingCompany() { return bookingCompany; }
    public void setBookingCompany(String bookingCompany) { this.bookingCompany = bookingCompany; }
    public Long getAgentCustomerId() { return agentCustomerId; }
    public void setAgentCustomerId(Long agentCustomerId) { this.agentCustomerId = agentCustomerId; }
}
