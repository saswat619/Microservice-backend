package com.travel360.report.repository;

import com.travel360.report.entity.KPIReport;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface KPIReportRepository extends JpaRepository<KPIReport, Long> {
    List<KPIReport> findByReportDateBetween(LocalDate startDate, LocalDate endDate);
}
