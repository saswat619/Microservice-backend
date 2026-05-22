package com.example.travel360.dto.response;

import com.example.travel360.entity.Itinerary;
import java.time.LocalDate;

public class ItineraryResponse {
    private Long itineraryId;
    private Long customerId;
    private String bookings;
    private LocalDate startDate;
    private LocalDate endDate;
    private Itinerary.Status status;

    public ItineraryResponse() {}

    public ItineraryResponse(Long itineraryId, Long customerId, String bookings,
                             LocalDate startDate, LocalDate endDate, Itinerary.Status status) {
        this.itineraryId = itineraryId;
        this.customerId = customerId;
        this.bookings = bookings;
        this.startDate = startDate;
        this.endDate = endDate;
        this.status = status;
    }

    public Long getItineraryId() { return itineraryId; }
    public void setItineraryId(Long itineraryId) { this.itineraryId = itineraryId; }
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
