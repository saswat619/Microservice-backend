package com.travel360.payment.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
public class SettlementRequest {
    @NotNull
    private Long partnerId;
    @NotNull @DecimalMin("0.01")
    private BigDecimal amount;
    @NotNull
    private LocalDate settlementDate;
    private String remarks;
}
