package com.travel360.user.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PartnerResponse {
    private Long partnerId;
    private String companyName;
    private String partnerType;
    private String contactEmail;
    private String contactPhone;
    private String address;
    private String status;
    private String registrationNumber;
}
