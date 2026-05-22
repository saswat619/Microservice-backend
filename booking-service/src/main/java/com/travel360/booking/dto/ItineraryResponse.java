package com.travel360.booking.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ItineraryResponse {
    private Long itineraryId;
    private Long customerId;
    private String bookings;
    private LocalDate startDate;
    private LocalDate endDate;
    private String status;
}
