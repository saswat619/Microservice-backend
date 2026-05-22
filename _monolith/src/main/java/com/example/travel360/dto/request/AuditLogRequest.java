package com.example.travel360.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class AuditLogRequest {

    @NotNull(message = "userId is required")
    private Long userId;

    @NotBlank(message = "action is required")
    @Size(max = 255)
    private String action;

    public AuditLogRequest() {}

    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }
    public String getAction() { return action; }
    public void setAction(String action) { this.action = action; }
}
