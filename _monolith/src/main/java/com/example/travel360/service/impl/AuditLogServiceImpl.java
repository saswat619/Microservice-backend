package com.example.travel360.service.impl;

import com.example.travel360.dto.request.AuditLogRequest;
import com.example.travel360.dto.response.AuditLogResponse;
import com.example.travel360.entity.AuditLog;
import com.example.travel360.entity.User;
import com.example.travel360.exception.ResourceNotFoundException;
import com.example.travel360.mapper.AuditLogMapper;
import com.example.travel360.repository.AuditLogRepository;
import com.example.travel360.repository.UserRepository;
import com.example.travel360.service.AuditLogService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@Transactional(readOnly = true)
public class AuditLogServiceImpl implements AuditLogService {

    private static final Logger log = LoggerFactory.getLogger(AuditLogServiceImpl.class);
    private final AuditLogRepository repo;
    private final AuditLogMapper mapper;
    private final UserRepository userRepo;

    public AuditLogServiceImpl(AuditLogRepository repo, AuditLogMapper mapper, UserRepository userRepo) {
        this.repo = repo;
        this.mapper = mapper;
        this.userRepo = userRepo;
    }

    @Transactional
    @Override
    public AuditLogResponse create(AuditLogRequest req) {
        AuditLog saved = repo.save(mapper.toEntity(req));
        log.info("Created audit log id={}", saved.getAuditId());
        return mapper.toResponse(saved);
    }

    @Override
    public AuditLogResponse getById(Long id) {
        AuditLog a = repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("AuditLog", "id", id));
        return mapper.toResponse(a);
    }

    @Override
    public Page<AuditLogResponse> getAll(Pageable pageable) {
        return repo.findAll(pageable).map(mapper::toResponse);
    }

    @Transactional
    @Override
    public void delete(Long id) {
        if (!repo.existsById(id)) throw new ResourceNotFoundException("AuditLog", "id", id);
        repo.deleteById(id);
        log.info("Deleted audit log id={}", id);
    }

    @Transactional
    @Override
    public void log(Long userId, String action) {
        try {
            User user = userRepo.findById(userId).orElse(null);
            if (user == null) {
                log.warn("Audit log skipped — user {} not found for action {}", userId, action);
                return;
            }
            AuditLog entry = new AuditLog();
            entry.setUser(user);
            entry.setAction(action);
            entry.setTimestamp(LocalDateTime.now());
            repo.save(entry);
            log.debug("Audit: userId={} action={}", userId, action);
        } catch (Exception e) {
            log.error("Failed to create audit log for userId={} action={}", userId, action, e);
        }
    }
}
