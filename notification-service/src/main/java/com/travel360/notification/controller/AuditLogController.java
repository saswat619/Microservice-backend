package com.travel360.notification.controller;

import com.travel360.notification.dto.AuditLogRequest;
import com.travel360.notification.dto.AuditLogResponse;
import com.travel360.notification.service.AuditLogService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/audit-logs")
@Tag(name = "Audit Logs", description = "Audit log management endpoints")
@RequiredArgsConstructor
public class AuditLogController {

    private final AuditLogService auditLogService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Create an audit log entry")
    public AuditLogResponse create(@Valid @RequestBody AuditLogRequest req) {
        return auditLogService.create(req);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get audit log by ID")
    public AuditLogResponse getById(@PathVariable Long id) {
        return auditLogService.getById(id);
    }

    @GetMapping
    @Operation(summary = "Get all audit logs (paginated)")
    public Page<AuditLogResponse> getAll(Pageable pageable) {
        return auditLogService.getAll(pageable);
    }

    @GetMapping("/user/{userId}")
    @Operation(summary = "Get audit logs for a user")
    public Page<AuditLogResponse> getByUserId(@PathVariable Long userId, Pageable pageable) {
        return auditLogService.getByUserId(userId, pageable);
    }
}
