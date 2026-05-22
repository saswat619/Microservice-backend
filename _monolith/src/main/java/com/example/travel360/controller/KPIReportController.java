package com.example.travel360.controller;

import com.example.travel360.dto.request.KPIReportRequest;
import com.example.travel360.dto.response.KPIReportResponse;
import com.example.travel360.service.KPIReportService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/kpi-reports")
@Tag(name = "KPI Reports", description = "Analytics & Reporting - KPI tracking")
@PreAuthorize("hasAnyRole('COMPLIANCE_OFFICER','ADMIN')")
public class KPIReportController {

    private final KPIReportService service;

    public KPIReportController(KPIReportService service) {
        this.service = service;
    }

    @PostMapping
    @Operation(summary = "Create KPI report")
    public ResponseEntity<KPIReportResponse> create(@Valid @RequestBody KPIReportRequest req) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.create(req));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update KPI report")
    public ResponseEntity<KPIReportResponse> update(@PathVariable Long id, @Valid @RequestBody KPIReportRequest req) {
        return ResponseEntity.ok(service.update(id, req));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get KPI report by id")
    public ResponseEntity<KPIReportResponse> getById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getById(id));
    }

    @GetMapping
    @Operation(summary = "List KPI reports (paginated)")
    public ResponseEntity<Page<KPIReportResponse>> getAll(Pageable pageable) {
        return ResponseEntity.ok(service.getAll(pageable));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Delete KPI report")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
