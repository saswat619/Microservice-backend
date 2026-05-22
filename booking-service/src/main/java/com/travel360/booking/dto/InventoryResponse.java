package com.travel360.booking.dto;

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
public class InventoryResponse {
    private Long inventoryId;
    private Long partnerId;
    private String itemType;
    private LocalDate availableDate;
    private Integer availability;
    private BigDecimal price;
    private String status;
}
