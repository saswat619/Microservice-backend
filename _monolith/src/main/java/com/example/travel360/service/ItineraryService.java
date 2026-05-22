package com.example.travel360.service;

import com.example.travel360.dto.request.ItineraryRequest;
import com.example.travel360.dto.response.ItineraryResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface ItineraryService {
    ItineraryResponse create(ItineraryRequest request);
    ItineraryResponse update(Long id, ItineraryRequest request);
    ItineraryResponse getById(Long id);
    Page<ItineraryResponse> getAll(Pageable pageable);
    void delete(Long id);
}
