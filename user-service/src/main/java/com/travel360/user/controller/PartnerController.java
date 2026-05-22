package com.travel360.user.controller;

import com.travel360.user.dto.PartnerRequest;
import com.travel360.user.dto.PartnerResponse;
import com.travel360.user.service.PartnerService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/partners")
@Tag(name = "Partners", description = "Partner management endpoints")
@RequiredArgsConstructor
public class PartnerController {

    private final PartnerService partnerService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Create a new partner")
    public PartnerResponse create(@Valid @RequestBody PartnerRequest req) {
        return partnerService.create(req);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update a partner by ID")
    public PartnerResponse update(@PathVariable Long id, @Valid @RequestBody PartnerRequest req) {
        return partnerService.update(id, req);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get a partner by ID")
    public PartnerResponse getById(@PathVariable Long id) {
        return partnerService.getById(id);
    }

    @GetMapping
    @Operation(summary = "Get all partners (paginated)")
    public Page<PartnerResponse> getAll(Pageable pageable) {
        return partnerService.getAll(pageable);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Delete a partner by ID")
    public void delete(@PathVariable Long id) {
        partnerService.delete(id);
    }
}
