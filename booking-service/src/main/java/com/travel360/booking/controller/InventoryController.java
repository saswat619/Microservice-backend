package com.travel360.booking.controller;

import com.travel360.booking.dto.InventoryRequest;
import com.travel360.booking.dto.InventoryResponse;
import com.travel360.booking.service.InventoryService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/inventory")
@Tag(name = "Inventory", description = "Inventory management endpoints")
@RequiredArgsConstructor
public class InventoryController {

    private final InventoryService inventoryService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Create inventory item")
    public InventoryResponse create(@Valid @RequestBody InventoryRequest req) {
        return inventoryService.create(req);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update inventory item")
    public InventoryResponse update(@PathVariable Long id, @Valid @RequestBody InventoryRequest req) {
        return inventoryService.update(id, req);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get inventory by ID")
    public InventoryResponse getById(@PathVariable Long id) {
        return inventoryService.getById(id);
    }

    @GetMapping
    @Operation(summary = "Get all inventory (paginated)")
    public Page<InventoryResponse> getAll(Pageable pageable) {
        return inventoryService.getAll(pageable);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Delete inventory item")
    public void delete(@PathVariable Long id) {
        inventoryService.delete(id);
    }
}
