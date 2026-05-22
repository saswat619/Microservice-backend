package com.example.travel360.dto.response;

import com.example.travel360.entity.Reservation;

import java.time.LocalDate;

public class ReservationResponse {
    private Long reservationId;
    private Long bookingId;
    private String details;
    private LocalDate startDate;
    private LocalDate endDate;
    private Reservation.Status status;

    public ReservationResponse() {}

    public ReservationResponse(Long reservationId, Long bookingId, String details,
                               LocalDate startDate, LocalDate endDate, Reservation.Status status) {
        this.reservationId = reservationId;
        this.bookingId = bookingId;
        this.details = details;
        this.startDate = startDate;
        this.endDate = endDate;
        this.status = status;
    }

    public Long getReservationId() { return reservationId; }
    public void setReservationId(Long reservationId) { this.reservationId = reservationId; }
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
