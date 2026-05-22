package com.example.travel360.dto.response;

import java.time.LocalDateTime;

public class ComplianceReportResponse {
    private Long reportId;
    private String scope;
    private String metrics;
    private LocalDateTime generatedDate;

    public ComplianceReportResponse() {}

    public ComplianceReportResponse(Long reportId, String scope, String metrics, LocalDateTime generatedDate) {
        this.reportId = reportId;
        this.scope = scope;
        this.metrics = metrics;
        this.generatedDate = generatedDate;
    }

    public Long getReportId() { return reportId; }
    public void setReportId(Long reportId) { this.reportId = reportId; }
    public String getScope() { return scope; }
    public void setScope(String scope) { this.scope = scope; }
    public String getMetrics() { return metrics; }
    public void setMetrics(String metrics) { this.metrics = metrics; }
    public LocalDateTime getGeneratedDate() { return generatedDate; }
    public void setGeneratedDate(LocalDateTime generatedDate) { this.generatedDate = generatedDate; }
}
