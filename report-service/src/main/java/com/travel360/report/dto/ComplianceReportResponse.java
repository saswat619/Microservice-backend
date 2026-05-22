package com.travel360.report.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ComplianceReportResponse {
    private Long reportId;
    private String title;
    private LocalDate reportDate;
    private String findings;
    private String status;
    private Long submittedByUserId;
    private String remarks;
}
