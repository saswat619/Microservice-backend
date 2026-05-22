package com.example.travel360.service;

import com.example.travel360.dto.request.InvoiceRequest;
import com.example.travel360.dto.response.InvoiceResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface InvoiceService {
    InvoiceResponse create(InvoiceRequest request);
    InvoiceResponse update(Long id, InvoiceRequest request);
    InvoiceResponse getById(Long id);
    Page<InvoiceResponse> getAll(Pageable pageable);
    void delete(Long id);
    InvoiceResponse markPaid(Long id);
}
