package com.travel360.notification.service;

import com.travel360.notification.dto.AuditLogRequest;
import com.travel360.notification.dto.AuditLogResponse;
import com.travel360.notification.entity.AuditLog;
import com.travel360.notification.repository.AuditLogRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Slf4j
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class AuditLogService {

    private final AuditLogRepository auditLogRepository;

    @Transactional
    public AuditLogResponse create(AuditLogRequest req) {
        AuditLog auditLog = AuditLog.builder()
                .userId(req.getUserId())
                .action(req.getAction())
                .details(req.getDetails())
                .ipAddress(req.getIpAddress())
                .build();
        AuditLog saved = auditLogRepository.save(auditLog);
        log.info("Created audit log id={} action={}", saved.getAuditLogId(), saved.getAction());
        return toResponse(saved);
    }

    public AuditLogResponse getById(Long id) {
        return auditLogRepository.findById(id)
                .map(this::toResponse)
                .orElseThrow(() -> new IllegalArgumentException("Audit log not found: " + id));
    }

    public Page<AuditLogResponse> getAll(Pageable pageable) {
        return auditLogRepository.findAll(pageable).map(this::toResponse);
    }

    public Page<AuditLogResponse> getByUserId(Long userId, Pageable pageable) {
        return auditLogRepository.findByUserId(userId, pageable).map(this::toResponse);
    }

    private AuditLogResponse toResponse(AuditLog a) {
        return AuditLogResponse.builder()
                .auditLogId(a.getAuditLogId())
                .userId(a.getUserId())
                .action(a.getAction())
                .details(a.getDetails())
                .ipAddress(a.getIpAddress())
                .createdAt(a.getCreatedAt())
                .build();
    }
}
