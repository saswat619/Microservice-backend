package com.example.travel360.mapper;

import com.example.travel360.dto.request.ReservationRequest;
import com.example.travel360.dto.response.ReservationResponse;
import com.example.travel360.entity.Booking;
import com.example.travel360.entity.Reservation;
import com.example.travel360.exception.ResourceNotFoundException;
import com.example.travel360.repository.BookingRepository;
import org.springframework.stereotype.Component;

@Component
public class ReservationMapper {

    private final BookingRepository bookingRepo;

    public ReservationMapper(BookingRepository bookingRepo) {
        this.bookingRepo = bookingRepo;
    }

    public Reservation toEntity(ReservationRequest r) {
        Reservation res = new Reservation();
        copyToEntity(r, res);
        return res;
    }

    public void copyToEntity(ReservationRequest r, Reservation res) {
        Booking booking = bookingRepo.findById(r.getBookingId())
                .orElseThrow(() -> new ResourceNotFoundException("Booking", "id", r.getBookingId()));
        res.setBooking(booking);
        res.setDetails(r.getDetails());
        res.setStartDate(r.getStartDate());
        res.setEndDate(r.getEndDate());
        res.setStatus(r.getStatus());
    }

    public ReservationResponse toResponse(Reservation r) {
        return new ReservationResponse(r.getReservationId(), r.getBooking().getBookingId(), r.getDetails(),
                r.getStartDate(), r.getEndDate(), r.getStatus());
    }
}
