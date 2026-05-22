package com.travel360.report.controller;

import com.travel360.report.dto.ComplianceReportRequest;
import com.travel360.report.dto.ComplianceReportResponse;
import com.travel360.report.service.ComplianceReportService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/compliance-reports")
@Tag(name = "Compliance Reports", description = "Compliance reporting endpoints")
@RequiredArgsConstructor
public class ComplianceReportController {

    private final ComplianceReportService complianceReportService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Create a compliance report")
    public ComplianceReportResponse create(@Valid @RequestBody ComplianceReportRequest req) {
        return complianceReportService.create(req);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update a compliance report")
    public ComplianceReportResponse update(@PathVariable Long id, @Valid @RequestBody ComplianceReportRequest req) {
        return complianceReportService.update(id, req);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get compliance report by ID")
    public ComplianceReportResponse getById(@PathVariable Long id) {
        return complianceReportService.getById(id);
    }

    @GetMapping
    @Operation(summary = "Get all compliance reports (paginated)")
    public Page<ComplianceReportResponse> getAll(Pageable pageable) {
        return complianceReportService.getAll(pageable);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Delete a compliance report")
    public void delete(@PathVariable Long id) {
        complianceReportService.delete(id);
    }
}
