package com.travel360.payment.controller;

import com.travel360.payment.dto.SettlementRequest;
import com.travel360.payment.dto.SettlementResponse;
import com.travel360.payment.service.SettlementService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/settlements")
@Tag(name = "Settlements", description = "Settlement management endpoints")
@RequiredArgsConstructor
public class SettlementController {

    private final SettlementService settlementService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Create a settlement")
    public SettlementResponse create(@Valid @RequestBody SettlementRequest req) {
        return settlementService.create(req);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update a settlement")
    public SettlementResponse update(@PathVariable Long id, @Valid @RequestBody SettlementRequest req) {
        return settlementService.update(id, req);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get settlement by ID")
    public SettlementResponse getById(@PathVariable Long id) {
        return settlementService.getById(id);
    }

    @GetMapping
    @Operation(summary = "Get all settlements (paginated)")
    public Page<SettlementResponse> getAll(Pageable pageable) {
        return settlementService.getAll(pageable);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Delete a settlement")
    public void delete(@PathVariable Long id) {
        settlementService.delete(id);
    }
}
