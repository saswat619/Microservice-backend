package com.travel360.payment.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SettlementResponse {
    private Long settlementId;
    private Long partnerId;
    private BigDecimal amount;
    private LocalDate settlementDate;
    private String status;
    private String remarks;
}
