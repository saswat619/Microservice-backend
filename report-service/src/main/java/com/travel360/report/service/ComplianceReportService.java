package com.travel360.report.service;

import com.travel360.report.dto.ComplianceReportRequest;
import com.travel360.report.dto.ComplianceReportResponse;
import com.travel360.report.entity.ComplianceReport;
import com.travel360.report.repository.ComplianceReportRepository;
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
public class ComplianceReportService {

    private final ComplianceReportRepository complianceReportRepository;

    @Transactional
    public ComplianceReportResponse create(ComplianceReportRequest req) {
        ComplianceReport report = ComplianceReport.builder()
                .title(req.getTitle())
                .reportDate(req.getReportDate())
                .findings(req.getFindings())
                .status(ComplianceReport.Status.PENDING)
                .submittedByUserId(req.getSubmittedByUserId())
                .remarks(req.getRemarks())
                .build();
        ComplianceReport saved = complianceReportRepository.save(report);
        log.info("Created compliance report id={}", saved.getReportId());
        return toResponse(saved);
    }

    @Transactional
    public ComplianceReportResponse update(Long id, ComplianceReportRequest req) {
        ComplianceReport r = getEntity(id);
        r.setTitle(req.getTitle());
        r.setReportDate(req.getReportDate());
        r.setFindings(req.getFindings());
        r.setSubmittedByUserId(req.getSubmittedByUserId());
        r.setRemarks(req.getRemarks());
        ComplianceReport saved = complianceReportRepository.save(r);
        log.info("Updated compliance report id={}", id);
        return toResponse(saved);
    }

    public ComplianceReportResponse getById(Long id) {
        return toResponse(getEntity(id));
    }

    public Page<ComplianceReportResponse> getAll(Pageable pageable) {
        return complianceReportRepository.findAll(pageable).map(this::toResponse);
    }

    @Transactional
    public void delete(Long id) {
        if (!complianceReportRepository.existsById(id)) throw new IllegalArgumentException("Compliance report not found: " + id);
        complianceReportRepository.deleteById(id);
        log.info("Deleted compliance report id={}", id);
    }

    private ComplianceReport getEntity(Long id) {
        return complianceReportRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Compliance report not found: " + id));
    }

    private ComplianceReportResponse toResponse(ComplianceReport r) {
        return ComplianceReportResponse.builder()
                .reportId(r.getReportId())
                .title(r.getTitle())
                .reportDate(r.getReportDate())
                .findings(r.getFindings())
                .status(r.getStatus().name())
                .submittedByUserId(r.getSubmittedByUserId())
                .remarks(r.getRemarks())
                .build();
    }
}
