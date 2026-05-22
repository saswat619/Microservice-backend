package com.example.travel360.service;

import com.example.travel360.dto.request.NotificationRequest;
import com.example.travel360.dto.response.NotificationResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface NotificationService {
    NotificationResponse create(NotificationRequest request);
    NotificationResponse update(Long id, NotificationRequest request);
    NotificationResponse getById(Long id);
    Page<NotificationResponse> getAll(Pageable pageable);
    void delete(Long id);
}
