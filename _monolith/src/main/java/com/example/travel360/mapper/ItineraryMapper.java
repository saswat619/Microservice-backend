package com.example.travel360.mapper;

import com.example.travel360.dto.request.ItineraryRequest;
import com.example.travel360.dto.response.ItineraryResponse;
import com.example.travel360.entity.Itinerary;
import com.example.travel360.entity.User;
import com.example.travel360.exception.ResourceNotFoundException;
import com.example.travel360.repository.UserRepository;
import org.springframework.stereotype.Component;

@Component
public class ItineraryMapper {

    private final UserRepository userRepo;

    public ItineraryMapper(UserRepository userRepo) {
        this.userRepo = userRepo;
    }

    public Itinerary toEntity(ItineraryRequest r) {
        Itinerary i = new Itinerary();
        copyToEntity(r, i);
        return i;
    }

    public void copyToEntity(ItineraryRequest r, Itinerary i) {
        User customer = userRepo.findById(r.getCustomerId())
                .orElseThrow(() -> new ResourceNotFoundException("User", "id", r.getCustomerId()));
        i.setCustomer(customer);
        i.setBookings(r.getBookings());
        i.setStartDate(r.getStartDate());
        i.setEndDate(r.getEndDate());
        i.setStatus(r.getStatus());
    }

    public ItineraryResponse toResponse(Itinerary i) {
        return new ItineraryResponse(i.getItineraryId(), i.getCustomer().getUserId(), i.getBookings(),
                i.getStartDate(), i.getEndDate(), i.getStatus());
    }
}
