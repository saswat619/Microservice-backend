package com.example.travel360.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class KPIReportRequest {

    @NotBlank(message = "scope is required")
    @Size(max = 200)
    private String scope;

    @Size(max = 2000)
    private String metrics;

    public KPIReportRequest() {}

    public String getScope() { return scope; }
    public void setScope(String scope) { this.scope = scope; }
    public String getMetrics() { return metrics; }
    public void setMetrics(String metrics) { this.metrics = metrics; }
}
