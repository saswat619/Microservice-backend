package com.travel360.report.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDate;

@Data
public class ComplianceReportRequest {
    @NotBlank
    private String title;
    @NotNull
    private LocalDate reportDate;
    @NotBlank
    private String findings;
    @NotNull
    private Long submittedByUserId;
    private String remarks;
}
