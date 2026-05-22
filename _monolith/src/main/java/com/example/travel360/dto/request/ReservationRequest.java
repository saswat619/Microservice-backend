package com.example.travel360.dto.request;

import com.example.travel360.entity.Reservation;
import jakarta.validation.constraints.*;

import java.time.LocalDate;

public class ReservationRequest {

    @NotNull(message = "bookingId is required")
    private Long bookingId;

    @NotBlank(message = "details is required")
    @Size(max = 500)
    private String details;

    @NotNull(message = "startDate is required")
    private LocalDate startDate;

    @NotNull(message = "endDate is required")
    private LocalDate endDate;

    @NotNull(message = "status is required")
    private Reservation.Status status;

    public ReservationRequest() {}

    public Long getBookingId() { return bookingId; }
    public void setBookingId(Long bookingId) { this.bookingId = bookingId; }
    public String getDetails() { return details; }
    public void setDetails(String details) { this.details = details; }
    public LocalDate getStartDate() { return startDate; }
    public void setStartDate(LocalDate startDate) { this.startDate = startDate; }
    public LocalDate getEndDate() { return endDate; }
    public void setEndDate(LocalDate endDate) { this.endDate = endDate; }
    public Reservation.Status getStatus() { return status; }
    public void setStatus(Reservation.Status status) { this.status = status; }
}
