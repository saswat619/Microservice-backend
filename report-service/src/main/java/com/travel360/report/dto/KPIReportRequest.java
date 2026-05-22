package com.travel360.report.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
public class KPIReportRequest {
    @NotBlank
    private String reportName;
    @NotNull
    private LocalDate reportDate;
    @NotNull @Min(0)
    private Integer totalBookings;
    @NotNull @DecimalMin("0")
    private BigDecimal totalRevenue;
    @NotNull @Min(0)
    private Integer newCustomers;
    @NotNull
    private BigDecimal conversionRate;
    private String notes;
}
