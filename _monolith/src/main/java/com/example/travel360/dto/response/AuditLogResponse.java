package com.example.travel360.dto.response;

import java.time.LocalDateTime;

public class AuditLogResponse {
    private Long auditId;
    private Long userId;
    private String action;
    private LocalDateTime timestamp;

    public AuditLogResponse() {}

    public AuditLogResponse(Long auditId, Long userId, String action, LocalDateTime timestamp) {
        this.auditId = auditId;
        this.userId = userId;
        this.action = action;
        this.timestamp = timestamp;
    }

    public Long getAuditId() { return auditId; }
    public void setAuditId(Long auditId) { this.auditId = auditId; }
    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }
    public String getAction() { return action; }
    public void setAction(String action) { this.action = action; }
    public LocalDateTime getTimestamp() { return timestamp; }
    public void setTimestamp(LocalDateTime timestamp) { this.timestamp = timestamp; }
}
