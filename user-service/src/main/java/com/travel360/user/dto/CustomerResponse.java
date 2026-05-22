package com.travel360.user.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CustomerResponse {
    private Long customerId;
    private Long userId;
    private String customerType;
    private String contactName;
    private String contactEmail;
    private String contactPhone;
    private String address;
    private Integer loyaltyPoints;
}
