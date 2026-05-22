package com.example.travel360.service;

import com.example.travel360.dto.request.ReservationRequest;
import com.example.travel360.dto.response.ReservationResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface ReservationService {
    ReservationResponse create(ReservationRequest request);
    ReservationResponse update(Long id, ReservationRequest request);
    ReservationResponse getById(Long id);
    Page<ReservationResponse> getAll(Pageable pageable);
    void delete(Long id);
}
