package com.example.travel360.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class ComplianceReportRequest {

    @NotBlank(message = "scope is required")
    @Size(max = 200)
    private String scope;

    @Size(max = 2000)
    private String metrics;

    public ComplianceReportRequest() {}

    public String getScope() { return scope; }
    public void setScope(String scope) { this.scope = scope; }
    public String getMetrics() { return metrics; }
    public void setMetrics(String metrics) { this.metrics = metrics; }
}
