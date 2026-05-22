package com.travel360.user.dto;

import com.travel360.user.entity.Partner;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class PartnerRequest {
    @NotBlank
    private String companyName;
    @NotNull
    private Partner.PartnerType partnerType;
    @NotBlank @Email
    private String contactEmail;
    private String contactPhone;
    private String address;
    private Partner.Status status;
    private String registrationNumber;
}
