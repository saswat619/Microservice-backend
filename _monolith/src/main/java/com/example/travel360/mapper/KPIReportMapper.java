package com.example.travel360.mapper;

import com.example.travel360.dto.request.KPIReportRequest;
import com.example.travel360.dto.response.KPIReportResponse;
import com.example.travel360.entity.KPIReport;

import java.time.LocalDateTime;

public final class KPIReportMapper {
    private KPIReportMapper() {}

    public static KPIReport toEntity(KPIReportRequest r) {
        KPIReport k = new KPIReport();
        k.setScope(r.getScope());
        k.setMetrics(r.getMetrics());
        k.setGeneratedDate(LocalDateTime.now());
        return k;
    }

    public static void copyToEntity(KPIReportRequest r, KPIReport k) {
        k.setScope(r.getScope());
        k.setMetrics(r.getMetrics());
    }

    public static KPIReportResponse toResponse(KPIReport k) {
        return new KPIReportResponse(k.getReportId(), k.getScope(), k.getMetrics(), k.getGeneratedDate());
    }
}
