package com.example.travel360.service;

import com.example.travel360.dto.request.ComplianceReportRequest;
import com.example.travel360.dto.response.ComplianceReportResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface ComplianceReportService {
    ComplianceReportResponse create(ComplianceReportRequest request);
    ComplianceReportResponse update(Long id, ComplianceReportRequest request);
    ComplianceReportResponse getById(Long id);
    Page<ComplianceReportResponse> getAll(Pageable pageable);
    void delete(Long id);
}
