package com.example.travel360.controller;

import com.example.travel360.dto.request.ItineraryRequest;
import com.example.travel360.dto.response.ItineraryResponse;
import com.example.travel360.service.ItineraryService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/itineraries")
@Tag(name = "Itineraries", description = "Itinerary - Unified trip view")
@PreAuthorize("hasAnyRole('TRAVELER','TRAVEL_AGENT','CORPORATE_MANAGER','ADMIN')")
public class ItineraryController {

    private final ItineraryService service;

    public ItineraryController(ItineraryService service) {
        this.service = service;
    }

    @PostMapping
    @Operation(summary = "Create itinerary")
    public ResponseEntity<ItineraryResponse> create(@Valid @RequestBody ItineraryRequest req) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.create(req));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update itinerary")
    public ResponseEntity<ItineraryResponse> update(@PathVariable Long id, @Valid @RequestBody ItineraryRequest req) {
        return ResponseEntity.ok(service.update(id, req));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get itinerary by id")
    public ResponseEntity<ItineraryResponse> getById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getById(id));
    }

    @GetMapping
    @Operation(summary = "List itineraries (paginated)")
    public ResponseEntity<Page<ItineraryResponse>> getAll(Pageable pageable) {
        return ResponseEntity.ok(service.getAll(pageable));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete itinerary")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
