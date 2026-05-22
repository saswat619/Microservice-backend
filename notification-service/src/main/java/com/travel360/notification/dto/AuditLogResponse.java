package com.travel360.notification.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AuditLogResponse {
    private Long auditLogId;
    private Long userId;
    private String action;
    private String details;
    private String ipAddress;
    private LocalDateTime createdAt;
}
