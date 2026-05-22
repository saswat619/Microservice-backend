package com.travel360.user.dto;

import com.travel360.user.entity.Customer;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class CustomerRequest {
    @NotNull
    private Long userId;
    @NotNull
    private Customer.CustomerType customerType;
    @NotBlank
    private String contactName;
    @NotBlank @Email
    private String contactEmail;
    private String contactPhone;
    private String address;
    private Integer loyaltyPoints;
}
