package com.travel360.report.service;

import com.travel360.report.dto.KPIReportRequest;
import com.travel360.report.dto.KPIReportResponse;
import com.travel360.report.entity.KPIReport;
import com.travel360.report.repository.KPIReportRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Slf4j
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class KPIReportService {

    private final KPIReportRepository kpiReportRepository;

    @Transactional
    public KPIReportResponse create(KPIReportRequest req) {
        KPIReport report = KPIReport.builder()
                .reportName(req.getReportName())
                .reportDate(req.getReportDate())
                .totalBookings(req.getTotalBookings())
                .totalRevenue(req.getTotalRevenue())
                .newCustomers(req.getNewCustomers())
                .conversionRate(req.getConversionRate())
                .notes(req.getNotes())
                .build();
        KPIReport saved = kpiReportRepository.save(report);
        log.info("Created KPI report id={}", saved.getReportId());
        return toResponse(saved);
    }

    @Transactional
    public KPIReportResponse update(Long id, KPIReportRequest req) {
        KPIReport r = getEntity(id);
        r.setReportName(req.getReportName());
        r.setReportDate(req.getReportDate());
        r.setTotalBookings(req.getTotalBookings());
        r.setTotalRevenue(req.getTotalRevenue());
        r.setNewCustomers(req.getNewCustomers());
        r.setConversionRate(req.getConversionRate());
        r.setNotes(req.getNotes());
        KPIReport saved = kpiReportRepository.save(r);
        log.info("Updated KPI report id={}", id);
        return toResponse(saved);
    }

    public KPIReportResponse getById(Long id) {
        return toResponse(getEntity(id));
    }

    public Page<KPIReportResponse> getAll(Pageable pageable) {
        return kpiReportRepository.findAll(pageable).map(this::toResponse);
    }

    @Transactional
    public void delete(Long id) {
        if (!kpiReportRepository.existsById(id)) throw new IllegalArgumentException("KPI Report not found: " + id);
        kpiReportRepository.deleteById(id);
        log.info("Deleted KPI report id={}", id);
    }

    private KPIReport getEntity(Long id) {
        return kpiReportRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("KPI Report not found: " + id));
    }

    private KPIReportResponse toResponse(KPIReport r) {
        return KPIReportResponse.builder()
                .reportId(r.getReportId())
                .reportName(r.getReportName())
                .reportDate(r.getReportDate())
                .totalBookings(r.getTotalBookings())
                .totalRevenue(r.getTotalRevenue())
                .newCustomers(r.getNewCustomers())
                .conversionRate(r.getConversionRate())
                .notes(r.getNotes())
                .build();
    }
}
