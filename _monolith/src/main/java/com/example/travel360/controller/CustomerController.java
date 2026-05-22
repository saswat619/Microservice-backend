package com.example.travel360.controller;

import com.example.travel360.dto.request.CustomerRequest;
import com.example.travel360.dto.response.CustomerResponse;
import com.example.travel360.service.CustomerService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/customers")
@Tag(name = "Customers", description = "Agent customer management")
@PreAuthorize("isAuthenticated()")
public class CustomerController {

    private final CustomerService service;

    public CustomerController(CustomerService service) {
        this.service = service;
    }

    @GetMapping
    @Operation(summary = "List customers (agent sees own, admin sees all)")
    public ResponseEntity<Page<CustomerResponse>> getAll(Pageable pageable, Authentication auth) {
        if (auth.getAuthorities().contains(new SimpleGrantedAuthority("ROLE_ADMIN"))) {
            return ResponseEntity.ok(service.getAll(pageable));
        }
        return ResponseEntity.ok(service.getAllForAgent(auth.getName(), pageable));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get customer by id")
    public ResponseEntity<CustomerResponse> getById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getById(id));
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('TRAVEL_AGENT','ADMIN')")
    @Operation(summary = "Create customer")
    public ResponseEntity<CustomerResponse> create(@Valid @RequestBody CustomerRequest req, Authentication auth) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.create(req, auth.getName()));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('TRAVEL_AGENT','ADMIN')")
    @Operation(summary = "Update customer")
    public ResponseEntity<CustomerResponse> update(@PathVariable Long id, @Valid @RequestBody CustomerRequest req, Authentication auth) {
        return ResponseEntity.ok(service.update(id, req, auth.getName()));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('TRAVEL_AGENT','ADMIN')")
    @Operation(summary = "Delete customer")
    public ResponseEntity<Void> delete(@PathVariable Long id, Authentication auth) {
        service.delete(id, auth.getName());
        return ResponseEntity.noContent().build();
    }
}

