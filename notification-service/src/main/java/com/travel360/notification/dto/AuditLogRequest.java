package com.travel360.notification.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class AuditLogRequest {
    @NotNull
    private Long userId;
    @NotBlank
    private String action;
    private String details;
    private String ipAddress;
}
