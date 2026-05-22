package com.example.travel360.dto.response;

import java.time.LocalDate;

public class CustomerResponse {
    private Long customerId;
    private Long agentId;
    private String name;
    private String email;
    private String phone;
    private LocalDate createdDate;

    public CustomerResponse() {}

    public CustomerResponse(Long customerId, Long agentId, String name, String email, String phone, LocalDate createdDate) {
        this.customerId = customerId;
        this.agentId = agentId;
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.createdDate = createdDate;
    }

    public Long getCustomerId() { return customerId; }
    public void setCustomerId(Long customerId) { this.customerId = customerId; }
    public Long getAgentId() { return agentId; }
    public void setAgentId(Long agentId) { this.agentId = agentId; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
    public LocalDate getCreatedDate() { return createdDate; }
    public void setCreatedDate(LocalDate createdDate) { this.createdDate = createdDate; }
}

