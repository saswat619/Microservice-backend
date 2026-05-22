package com.travel360.booking.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
public class InventoryRequest {
    @NotNull
    private Long partnerId;
    @NotBlank
    private String itemType;
    @NotNull
    private LocalDate availableDate;
    @NotNull @Min(0)
    private Integer availability;
    @NotNull @DecimalMin("0.01")
    private BigDecimal price;
}
