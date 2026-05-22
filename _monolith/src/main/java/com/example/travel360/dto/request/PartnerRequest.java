package com.example.travel360.dto.request;

import com.example.travel360.entity.Partner;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class PartnerRequest {

    @NotBlank(message = "Name is required")
    @Size(max = 150)
    private String name;

    @NotNull(message = "Type is required")
    private Partner.Type type;

    @NotNull(message = "Status is required")
    private Partner.Status status;

    public PartnerRequest() {}

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public Partner.Type getType() { return type; }
    public void setType(Partner.Type type) { this.type = type; }
    public Partner.Status getStatus() { return status; }
    public void setStatus(Partner.Status status) { this.status = status; }
}
