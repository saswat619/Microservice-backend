package com.example.travel360.mapper;

import com.example.travel360.dto.request.BookingRequest;
import com.example.travel360.dto.response.BookingResponse;
import com.example.travel360.entity.Booking;
import com.example.travel360.entity.Partner;
import com.example.travel360.entity.User;
import com.example.travel360.exception.ResourceNotFoundException;
import com.example.travel360.repository.PartnerRepository;
import com.example.travel360.repository.UserRepository;
import org.springframework.stereotype.Component;

@Component
public class BookingMapper {

    private final UserRepository userRepo;
    private final PartnerRepository partnerRepo;

    public BookingMapper(UserRepository userRepo, PartnerRepository partnerRepo) {
        this.userRepo = userRepo;
        this.partnerRepo = partnerRepo;
    }

    public Booking toEntity(BookingRequest r) {
        Booking b = new Booking();
        copyToEntity(r, b);
        return b;
    }

    public void copyToEntity(BookingRequest r, Booking b) {
        User customer = userRepo.findById(r.getCustomerId())
                .orElseThrow(() -> new ResourceNotFoundException("User", "id", r.getCustomerId()));
        Partner partner = partnerRepo.findById(r.getPartnerId())
                .orElseThrow(() -> new ResourceNotFoundException("Partner", "id", r.getPartnerId()));
        b.setCustomer(customer);
        b.setPartner(partner);
        b.setItemType(r.getItemType());
        b.setDate(r.getDate());
        b.setStatus(r.getStatus());
        b.setAmount(r.getAmount());
    }

    public BookingResponse toResponse(Booking b) {
        BookingResponse resp = new BookingResponse(b.getBookingId(), b.getCustomer().getUserId(), b.getPartner().getPartnerId(),
                b.getItemType(), b.getDate(), b.getStatus(), b.getAmount());
        resp.setPurpose(b.getPurpose());
        resp.setCreatedBy(b.getCreatedBy());
        resp.setCreatedAt(b.getCreatedAt());
        resp.setBookingCompany(b.getBookingCompany());
        resp.setAgentCustomerId(b.getAgentCustomerId());
        return resp;
    }
}
