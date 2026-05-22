package com.example.travel360.controller;

import com.example.travel360.dto.request.ComplianceReportRequest;
import com.example.travel360.dto.response.ComplianceReportResponse;
import com.example.travel360.service.ComplianceReportService;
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
@RequestMapping("/api/v1/compliance-reports")
@Tag(name = "Compliance Reports", description = "Compliance & Audit - Regulatory reports")
@PreAuthorize("hasAnyRole('COMPLIANCE_OFFICER','ADMIN')")
public class ComplianceReportController {

    private final ComplianceReportService service;

    public ComplianceReportController(ComplianceReportService service) {
        this.service = service;
    }

    @PostMapping
    @Operation(summary = "Create compliance report")
    public ResponseEntity<ComplianceReportResponse> create(@Valid @RequestBody ComplianceReportRequest req) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.create(req));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update compliance report")
    public ResponseEntity<ComplianceReportResponse> update(@PathVariable Long id, @Valid @RequestBody ComplianceReportRequest req) {
        return ResponseEntity.ok(service.update(id, req));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get compliance report by id")
    public ResponseEntity<ComplianceReportResponse> getById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getById(id));
    }

    @GetMapping
    @Operation(summary = "List compliance reports (paginated)")
    public ResponseEntity<Page<ComplianceReportResponse>> getAll(Pageable pageable) {
        return ResponseEntity.ok(service.getAll(pageable));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete compliance report")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
