package com.travel360.report.service;

import com.travel360.report.dto.KPIReportRequest;
import com.travel360.report.dto.KPIReportResponse;
import com.travel360.report.entity.KPIReport;
import com.travel360.report.repository.KPIReportRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class KPIReportServiceTest {

    @Mock
    private KPIReportRepository kpiReportRepository;

    @InjectMocks
    private KPIReportService kpiReportService;

    private KPIReport report;

    @BeforeEach
    void setUp() {
        report = KPIReport.builder()
                .reportId(1L)
                .reportName("Q1 2026 KPIs")
                .reportDate(LocalDate.of(2026, 3, 31))
                .totalBookings(250)
                .totalRevenue(new BigDecimal("125000.00"))
                .newCustomers(45)
                .conversionRate(new BigDecimal("0.18"))
                .notes("Strong quarter")
                .build();
    }

    @Test
    void create_shouldSaveAndReturnKPIReport() {
        KPIReportRequest req = new KPIReportRequest();
        req.setReportName("Q1 2026 KPIs");
        req.setReportDate(LocalDate.of(2026, 3, 31));
        req.setTotalBookings(250);
        req.setTotalRevenue(new BigDecimal("125000.00"));
        req.setNewCustomers(45);
        req.setConversionRate(new BigDecimal("0.18"));
        req.setNotes("Strong quarter");

        when(kpiReportRepository.save(any(KPIReport.class))).thenReturn(report);

        KPIReportResponse response = kpiReportService.create(req);

        assertThat(response.getReportId()).isEqualTo(1L);
        assertThat(response.getReportName()).isEqualTo("Q1 2026 KPIs");
        assertThat(response.getTotalBookings()).isEqualTo(250);
        verify(kpiReportRepository).save(any(KPIReport.class));
    }

    @Test
    void getById_shouldReturnReport() {
        when(kpiReportRepository.findById(1L)).thenReturn(Optional.of(report));

        KPIReportResponse response = kpiReportService.getById(1L);

        assertThat(response.getReportId()).isEqualTo(1L);
        assertThat(response.getReportName()).isEqualTo("Q1 2026 KPIs");
    }

    @Test
    void getById_shouldThrowWhenNotFound() {
        when(kpiReportRepository.findById(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> kpiReportService.getById(99L))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("KPI Report not found: 99");
    }

    @Test
    void delete_shouldDeleteExistingReport() {
        when(kpiReportRepository.existsById(1L)).thenReturn(true);

        kpiReportService.delete(1L);

        verify(kpiReportRepository).deleteById(1L);
    }

    @Test
    void delete_shouldThrowWhenNotFound() {
        when(kpiReportRepository.existsById(99L)).thenReturn(false);

        assertThatThrownBy(() -> kpiReportService.delete(99L))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("KPI Report not found: 99");
    }

    @Test
    void update_shouldUpdateExistingReport() {
        KPIReportRequest req = new KPIReportRequest();
        req.setReportName("Q1 2026 KPIs Updated");
        req.setReportDate(LocalDate.of(2026, 3, 31));
        req.setTotalBookings(300);
        req.setTotalRevenue(new BigDecimal("150000.00"));
        req.setNewCustomers(55);
        req.setConversionRate(new BigDecimal("0.20"));

        when(kpiReportRepository.findById(1L)).thenReturn(Optional.of(report));
        when(kpiReportRepository.save(any(KPIReport.class))).thenAnswer(inv -> inv.getArgument(0));

        KPIReportResponse response = kpiReportService.update(1L, req);

        assertThat(response.getReportName()).isEqualTo("Q1 2026 KPIs Updated");
        assertThat(response.getTotalBookings()).isEqualTo(300);
    }
}
