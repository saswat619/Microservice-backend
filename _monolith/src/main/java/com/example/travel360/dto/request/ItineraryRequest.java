package com.example.travel360.dto.request;

import com.example.travel360.entity.Itinerary;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

public class ItineraryRequest {

    @NotNull(message = "customerId is required")
    private Long customerId;

    @Size(max = 1000)
    private String bookings;

    @NotNull(message = "startDate is required")
    private LocalDate startDate;

    @NotNull(message = "endDate is required")
    private LocalDate endDate;

    @NotNull(message = "status is required")
    private Itinerary.Status status;

    public ItineraryRequest() {}

    public Long getCustomerId() { return customerId; }
    public void setCustomerId(Long customerId) { this.customerId = customerId; }
    public String getBookings() { return bookings; }
    public void setBookings(String bookings) { this.bookings = bookings; }
    public LocalDate getStartDate() { return startDate; }
    public void setStartDate(LocalDate startDate) { this.startDate = startDate; }
    public LocalDate getEndDate() { return endDate; }
    public void setEndDate(LocalDate endDate) { this.endDate = endDate; }
    public Itinerary.Status getStatus() { return status; }
    public void setStatus(Itinerary.Status status) { this.status = status; }
}
