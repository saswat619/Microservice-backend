package com.example.travel360.dto.response;

import com.example.travel360.entity.Partner;

public class PartnerResponse {
    private Long partnerId;
    private String name;
    private Partner.Type type;
    private Partner.Status status;

    public PartnerResponse() {}

    public PartnerResponse(Long partnerId, String name, Partner.Type type, Partner.Status status) {
        this.partnerId = partnerId;
        this.name = name;
        this.type = type;
        this.status = status;
    }

    public Long getPartnerId() { return partnerId; }
    public void setPartnerId(Long partnerId) { this.partnerId = partnerId; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public Partner.Type getType() { return type; }
    public void setType(Partner.Type type) { this.type = type; }
    public Partner.Status getStatus() { return status; }
    public void setStatus(Partner.Status status) { this.status = status; }
}
