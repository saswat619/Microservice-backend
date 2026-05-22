package com.example.travel360.controller;

import com.example.travel360.dto.response.SettlementResponse;
import com.example.travel360.service.SettlementService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/settlements")
@Tag(name = "Settlements", description = "Partner settlement management")
@PreAuthorize("hasAnyRole('FINANCE_OFFICER','ADMIN')")
public class SettlementController {

    private final SettlementService service;

    public SettlementController(SettlementService service) {
        this.service = service;
    }

    @GetMapping
    @Operation(summary = "List all settlements (paginated)")
    public ResponseEntity<Page<SettlementResponse>> getAll(Pageable pageable) {
        return ResponseEntity.ok(service.getAll(pageable));
    }

    @PutMapping("/{id}/complete")
    @Operation(summary = "Mark settlement as completed")
    public ResponseEntity<SettlementResponse> markCompleted(@PathVariable Long id) {
        return ResponseEntity.ok(service.markCompleted(id));
    }
}

