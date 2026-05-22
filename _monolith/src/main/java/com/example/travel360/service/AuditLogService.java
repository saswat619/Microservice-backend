package com.example.travel360.service;

import com.example.travel360.dto.request.AuditLogRequest;
import com.example.travel360.dto.response.AuditLogResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface AuditLogService {
    AuditLogResponse create(AuditLogRequest request);
    AuditLogResponse getById(Long id);
    Page<AuditLogResponse> getAll(Pageable pageable);
    void delete(Long id);
    void log(Long userId, String action);
}
