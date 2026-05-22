package com.travel360.booking.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class BookingResponse {
    private Long bookingId;
    private Long customerId;
    private Long partnerId;
    private String itemType;
    private LocalDate date;
    private String status;
    private BigDecimal amount;
    private String purpose;
    private String bookingCompany;
    private LocalDateTime createdAt;
}
