package com.travel360.report.repository;

import com.travel360.report.entity.ComplianceReport;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ComplianceReportRepository extends JpaRepository<ComplianceReport, Long> {
    Page<ComplianceReport> findByStatus(ComplianceReport.Status status, Pageable pageable);
    Page<ComplianceReport> findBySubmittedByUserId(Long userId, Pageable pageable);
}
