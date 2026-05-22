package com.travel360.report.controller;

import com.travel360.report.dto.KPIReportRequest;
import com.travel360.report.dto.KPIReportResponse;
import com.travel360.report.service.KPIReportService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/kpi-reports")
@Tag(name = "KPI Reports", description = "KPI reporting endpoints")
@RequiredArgsConstructor
public class KPIReportController {

    private final KPIReportService kpiReportService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Create a KPI report")
    public KPIReportResponse create(@Valid @RequestBody KPIReportRequest req) {
        return kpiReportService.create(req);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update a KPI report")
    public KPIReportResponse update(@PathVariable Long id, @Valid @RequestBody KPIReportRequest req) {
        return kpiReportService.update(id, req);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get KPI report by ID")
    public KPIReportResponse getById(@PathVariable Long id) {
        return kpiReportService.getById(id);
    }

    @GetMapping
    @Operation(summary = "Get all KPI reports (paginated)")
    public Page<KPIReportResponse> getAll(Pageable pageable) {
        return kpiReportService.getAll(pageable);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Delete a KPI report")
    public void delete(@PathVariable Long id) {
        kpiReportService.delete(id);
    }
}
