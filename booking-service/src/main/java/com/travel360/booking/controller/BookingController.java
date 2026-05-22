package com.travel360.booking.controller;

import com.travel360.booking.dto.BookingRequest;
import com.travel360.booking.dto.BookingResponse;
import com.travel360.booking.service.BookingService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/bookings")
@Tag(name = "Bookings", description = "Booking management endpoints")
@RequiredArgsConstructor
public class BookingController {

    private final BookingService bookingService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Create a booking")
    public BookingResponse create(@Valid @RequestBody BookingRequest req) {
        return bookingService.create(req);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update a booking")
    public BookingResponse update(@PathVariable Long id, @Valid @RequestBody BookingRequest req) {
        return bookingService.update(id, req);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get booking by ID")
    public BookingResponse getById(@PathVariable Long id) {
        return bookingService.getById(id);
    }

    @GetMapping
    @Operation(summary = "Get all bookings (paginated)")
    public Page<BookingResponse> getAll(Pageable pageable) {
        return bookingService.getAll(pageable);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Delete a booking")
    public void delete(@PathVariable Long id) {
        bookingService.delete(id);
    }

    @PostMapping("/{id}/approve")
    @Operation(summary = "Approve a business booking")
    public BookingResponse approve(@PathVariable Long id) {
        return bookingService.approve(id);
    }

    @PostMapping("/{id}/reject")
    @Operation(summary = "Reject a booking")
    public BookingResponse reject(@PathVariable Long id, @RequestParam(required = false) String reason) {
        return bookingService.reject(id, reason);
    }

    @PostMapping("/{id}/cancel")
    @Operation(summary = "Cancel a booking")
    public BookingResponse cancel(@PathVariable Long id) {
        return bookingService.cancel(id);
    }
}
