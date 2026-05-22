package com.travel360.booking.controller;

import com.travel360.booking.dto.ItineraryRequest;
import com.travel360.booking.dto.ItineraryResponse;
import com.travel360.booking.service.ItineraryService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/itineraries")
@Tag(name = "Itineraries", description = "Itinerary management endpoints")
@RequiredArgsConstructor
public class ItineraryController {

    private final ItineraryService itineraryService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Create an itinerary")
    public ItineraryResponse create(@Valid @RequestBody ItineraryRequest req) {
        return itineraryService.create(req);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update an itinerary")
    public ItineraryResponse update(@PathVariable Long id, @Valid @RequestBody ItineraryRequest req) {
        return itineraryService.update(id, req);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get itinerary by ID")
    public ItineraryResponse getById(@PathVariable Long id) {
        return itineraryService.getById(id);
    }

    @GetMapping
    @Operation(summary = "Get all itineraries (paginated)")
    public Page<ItineraryResponse> getAll(Pageable pageable) {
        return itineraryService.getAll(pageable);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Delete an itinerary")
    public void delete(@PathVariable Long id) {
        itineraryService.delete(id);
    }
}
