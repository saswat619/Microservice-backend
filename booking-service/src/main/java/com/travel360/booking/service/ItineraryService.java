package com.travel360.booking.service;

import com.travel360.booking.dto.ItineraryRequest;
import com.travel360.booking.dto.ItineraryResponse;
import com.travel360.booking.entity.Itinerary;
import com.travel360.booking.repository.ItineraryRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Slf4j
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class ItineraryService {

    private final ItineraryRepository itineraryRepository;

    @Transactional
    public ItineraryResponse create(ItineraryRequest req) {
        Itinerary itinerary = Itinerary.builder()
                .customerId(req.getCustomerId())
                .bookings(req.getBookings())
                .startDate(req.getStartDate())
                .endDate(req.getEndDate())
                .status(Itinerary.Status.DRAFT)
                .build();
        Itinerary saved = itineraryRepository.save(itinerary);
        log.info("Created itinerary id={}", saved.getItineraryId());
        return toResponse(saved);
    }

    @Transactional
    public ItineraryResponse update(Long id, ItineraryRequest req) {
        Itinerary it = getEntity(id);
        it.setCustomerId(req.getCustomerId());
        it.setBookings(req.getBookings());
        it.setStartDate(req.getStartDate());
        it.setEndDate(req.getEndDate());
        Itinerary saved = itineraryRepository.save(it);
        return toResponse(saved);
    }

    public ItineraryResponse getById(Long id) {
        return toResponse(getEntity(id));
    }

    public Page<ItineraryResponse> getAll(Pageable pageable) {
        return itineraryRepository.findAll(pageable).map(this::toResponse);
    }

    @Transactional
    public void delete(Long id) {
        if (!itineraryRepository.existsById(id)) throw new IllegalArgumentException("Itinerary not found: " + id);
        itineraryRepository.deleteById(id);
        log.info("Deleted itinerary id={}", id);
    }

    private Itinerary getEntity(Long id) {
        return itineraryRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Itinerary not found: " + id));
    }

    private ItineraryResponse toResponse(Itinerary i) {
        return ItineraryResponse.builder()
                .itineraryId(i.getItineraryId())
                .customerId(i.getCustomerId())
                .bookings(i.getBookings())
                .startDate(i.getStartDate())
                .endDate(i.getEndDate())
                .status(i.getStatus().name())
                .build();
    }
}
