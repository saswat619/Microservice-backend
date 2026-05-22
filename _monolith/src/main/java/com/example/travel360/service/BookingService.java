package com.example.travel360.service;

import com.example.travel360.dto.request.BookingRequest;
import com.example.travel360.dto.response.BookingResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface BookingService {
    BookingResponse create(BookingRequest request);
    BookingResponse update(Long id, BookingRequest request);
    BookingResponse getById(Long id);
    Page<BookingResponse> getAll(Pageable pageable);
    void delete(Long id);
    BookingResponse approve(Long id);
    BookingResponse reject(Long id, String reason);
    BookingResponse cancel(Long id, String userEmail);
}
