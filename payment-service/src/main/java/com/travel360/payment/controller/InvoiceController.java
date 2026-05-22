package com.travel360.payment.controller;

import com.travel360.payment.dto.InvoiceRequest;
import com.travel360.payment.dto.InvoiceResponse;
import com.travel360.payment.service.InvoiceService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/invoices")
@Tag(name = "Invoices", description = "Invoice management endpoints")
@RequiredArgsConstructor
public class InvoiceController {

    private final InvoiceService invoiceService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Create an invoice")
    public InvoiceResponse create(@Valid @RequestBody InvoiceRequest req) {
        return invoiceService.create(req);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update an invoice")
    public InvoiceResponse update(@PathVariable Long id, @Valid @RequestBody InvoiceRequest req) {
        return invoiceService.update(id, req);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get invoice by ID")
    public InvoiceResponse getById(@PathVariable Long id) {
        return invoiceService.getById(id);
    }

    @GetMapping
    @Operation(summary = "Get all invoices (paginated)")
    public Page<InvoiceResponse> getAll(Pageable pageable) {
        return invoiceService.getAll(pageable);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Delete an invoice")
    public void delete(@PathVariable Long id) {
        invoiceService.delete(id);
    }
}
