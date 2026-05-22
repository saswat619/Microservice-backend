package com.travel360.payment.controller;

import com.travel360.payment.dto.PaymentRequest;
import com.travel360.payment.dto.PaymentResponse;
import com.travel360.payment.service.PaymentService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/payments")
@Tag(name = "Payments", description = "Payment management endpoints")
@RequiredArgsConstructor
public class PaymentController {

    private final PaymentService paymentService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Create a payment")
    public PaymentResponse create(@Valid @RequestBody PaymentRequest req) {
        return paymentService.create(req);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update a payment")
    public PaymentResponse update(@PathVariable Long id, @Valid @RequestBody PaymentRequest req) {
        return paymentService.update(id, req);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get payment by ID")
    public PaymentResponse getById(@PathVariable Long id) {
        return paymentService.getById(id);
    }

    @GetMapping
    @Operation(summary = "Get all payments (paginated)")
    public Page<PaymentResponse> getAll(Pageable pageable) {
        return paymentService.getAll(pageable);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Delete a payment")
    public void delete(@PathVariable Long id) {
        paymentService.delete(id);
    }

    @PostMapping("/{id}/refund")
    @Operation(summary = "Refund a payment")
    public PaymentResponse refund(@PathVariable Long id) {
        return paymentService.refund(id);
    }
}
