package com.example.travel360.mapper;

import com.example.travel360.dto.request.InvoiceRequest;
import com.example.travel360.dto.response.InvoiceResponse;
import com.example.travel360.entity.Booking;
import com.example.travel360.entity.Invoice;
import com.example.travel360.exception.ResourceNotFoundException;
import com.example.travel360.repository.BookingRepository;
import org.springframework.stereotype.Component;

@Component
public class InvoiceMapper {

    private final BookingRepository bookingRepo;

    public InvoiceMapper(BookingRepository bookingRepo) {
        this.bookingRepo = bookingRepo;
    }

    public Invoice toEntity(InvoiceRequest r) {
        Invoice i = new Invoice();
        copyToEntity(r, i);
        return i;
    }

    public void copyToEntity(InvoiceRequest r, Invoice i) {
        Booking booking = bookingRepo.findById(r.getBookingId())
                .orElseThrow(() -> new ResourceNotFoundException("Booking", "id", r.getBookingId()));
        i.setBooking(booking);
        i.setAmount(r.getAmount());
        i.setDate(r.getDate());
        i.setStatus(r.getStatus());
    }

    public InvoiceResponse toResponse(Invoice i) {
        return new InvoiceResponse(i.getInvoiceId(), i.getBooking().getBookingId(), i.getAmount(), i.getDate(), i.getStatus());
    }
}
