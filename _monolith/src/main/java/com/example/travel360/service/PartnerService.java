package com.example.travel360.service;

import com.example.travel360.dto.request.PartnerRequest;
import com.example.travel360.dto.response.PartnerResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface PartnerService {
    PartnerResponse create(PartnerRequest request);
    PartnerResponse update(Long id, PartnerRequest request);
    PartnerResponse getById(Long id);
    Page<PartnerResponse> getAll(Pageable pageable);
    void delete(Long id);
}
