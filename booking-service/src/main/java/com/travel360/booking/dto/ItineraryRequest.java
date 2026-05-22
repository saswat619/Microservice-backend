package com.travel360.booking.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDate;

@Data
public class ItineraryRequest {
    @NotNull
    private Long customerId;
    private String bookings;
    @NotNull
    private LocalDate startDate;
    @NotNull
    private LocalDate endDate;
}
