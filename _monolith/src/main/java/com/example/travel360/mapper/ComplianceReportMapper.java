package com.example.travel360.mapper;

import com.example.travel360.dto.request.ComplianceReportRequest;
import com.example.travel360.dto.response.ComplianceReportResponse;
import com.example.travel360.entity.ComplianceReport;

import java.time.LocalDateTime;

public final class ComplianceReportMapper {
    private ComplianceReportMapper() {}

    public static ComplianceReport toEntity(ComplianceReportRequest r) {
        ComplianceReport c = new ComplianceReport();
        c.setScope(r.getScope());
        c.setMetrics(r.getMetrics());
        c.setGeneratedDate(LocalDateTime.now());
        return c;
    }

    public static void copyToEntity(ComplianceReportRequest r, ComplianceReport c) {
        c.setScope(r.getScope());
        c.setMetrics(r.getMetrics());
    }

    public static ComplianceReportResponse toResponse(ComplianceReport c) {
        return new ComplianceReportResponse(c.getReportId(), c.getScope(), c.getMetrics(), c.getGeneratedDate());
    }
}
