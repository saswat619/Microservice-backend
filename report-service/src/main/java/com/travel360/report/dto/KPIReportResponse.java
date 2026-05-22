package com.travel360.report.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class KPIReportResponse {
    private Long reportId;
    private String reportName;
    private LocalDate reportDate;
    private Integer totalBookings;
    private BigDecimal totalRevenue;
    private Integer newCustomers;
    private BigDecimal conversionRate;
    private String notes;
}
