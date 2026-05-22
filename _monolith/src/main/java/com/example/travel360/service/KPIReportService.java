package com.example.travel360.service;

import com.example.travel360.dto.request.KPIReportRequest;
import com.example.travel360.dto.response.KPIReportResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface KPIReportService {
    KPIReportResponse create(KPIReportRequest request);
    KPIReportResponse update(Long id, KPIReportRequest request);
    KPIReportResponse getById(Long id);
    Page<KPIReportResponse> getAll(Pageable pageable);
    void delete(Long id);
}
