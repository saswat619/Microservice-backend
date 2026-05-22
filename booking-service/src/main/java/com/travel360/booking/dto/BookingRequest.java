package com.travel360.booking.dto;

import com.travel360.booking.entity.Booking;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
public class BookingRequest {
    @NotNull
    private Long customerId;
    @NotNull
    private Long partnerId;
    @NotBlank
    private String itemType;
    @NotNull
    private LocalDate date;
    @NotNull @DecimalMin("0.01")
    private BigDecimal amount;
    private Booking.Purpose purpose;
    private String bookingCompany;
}
