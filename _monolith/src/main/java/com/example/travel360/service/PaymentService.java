package com.example.travel360.service;

import com.example.travel360.dto.request.PaymentRequest;
import com.example.travel360.dto.response.PaymentResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface PaymentService {
    PaymentResponse create(PaymentRequest request);
    PaymentResponse update(Long id, PaymentRequest request);
    PaymentResponse getById(Long id);
    Page<PaymentResponse> getAll(Pageable pageable);
    void delete(Long id);
    PaymentResponse refund(Long id);
}
