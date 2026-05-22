package com.example.travel360.controller;

import com.example.travel360.dto.request.BookingCheckoutRequest;
import com.example.travel360.dto.request.BookingRequest;
import com.example.travel360.dto.response.BookingCheckoutResponse;
import com.example.travel360.dto.response.BookingResponse;
import com.example.travel360.service.BookingService;
import com.example.travel360.service.CheckoutService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/bookings")
@Tag(name = "Bookings", description = "Booking & Reservation - Booking management")
@PreAuthorize("isAuthenticated()")
public class BookingController {

    private final BookingService service;
    private final CheckoutService checkoutService;

    public BookingController(BookingService service, CheckoutService checkoutService) {
        this.service = service;
        this.checkoutService = checkoutService;
    }

    @PostMapping
    @Operation(summary = "Create booking")
    public ResponseEntity<BookingResponse> create(@Valid @RequestBody BookingRequest req) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.create(req));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update booking")
    public ResponseEntity<BookingResponse> update(@PathVariable Long id, @Valid @RequestBody BookingRequest req) {
        return ResponseEntity.ok(service.update(id, req));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get booking by id")
    public ResponseEntity<BookingResponse> getById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getById(id));
    }

    @GetMapping
    @Operation(summary = "List bookings (paginated)")
    public ResponseEntity<Page<BookingResponse>> getAll(Pageable pageable) {
        return ResponseEntity.ok(service.getAll(pageable));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete booking")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/checkout")
    @PreAuthorize("hasAnyRole('TRAVELER','TRAVEL_AGENT')")
    @Operation(summary = "Full checkout: booking + reservation + invoice + payment in one transaction")
    public ResponseEntity<BookingCheckoutResponse> checkout(@Valid @RequestBody BookingCheckoutRequest req, Authentication auth) {
        return ResponseEntity.status(HttpStatus.CREATED).body(checkoutService.checkout(req, auth.getName()));
    }

    @PutMapping("/{id}/approve")
    @PreAuthorize("hasAnyRole('CORPORATE_MANAGER','ADMIN')")
    @Operation(summary = "Approve a pending business booking")
    public ResponseEntity<BookingResponse> approve(@PathVariable Long id) {
        return ResponseEntity.ok(service.approve(id));
    }

    @PutMapping("/{id}/reject")
    @PreAuthorize("hasAnyRole('CORPORATE_MANAGER','ADMIN')")
    @Operation(summary = "Reject a pending business booking")
    public ResponseEntity<BookingResponse> reject(@PathVariable Long id, @RequestBody java.util.Map<String, String> body) {
        return ResponseEntity.ok(service.reject(id, body.getOrDefault("reason", "")));
    }

    @PutMapping("/{id}/cancel")
    @PreAuthorize("hasAnyRole('TRAVELER','ADMIN')")
    @Operation(summary = "Cancel a booking (refunds payment, restores inventory)")
    public ResponseEntity<BookingResponse> cancel(@PathVariable Long id, Authentication auth) {
        return ResponseEntity.ok(service.cancel(id, auth.getName()));
    }
}
