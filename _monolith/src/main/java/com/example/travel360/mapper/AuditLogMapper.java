package com.example.travel360.mapper;

import com.example.travel360.dto.request.AuditLogRequest;
import com.example.travel360.dto.response.AuditLogResponse;
import com.example.travel360.entity.AuditLog;
import com.example.travel360.entity.User;
import com.example.travel360.exception.ResourceNotFoundException;
import com.example.travel360.repository.UserRepository;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class AuditLogMapper {

    private final UserRepository userRepo;

    public AuditLogMapper(UserRepository userRepo) {
        this.userRepo = userRepo;
    }

    public AuditLog toEntity(AuditLogRequest req) {
        AuditLog a = new AuditLog();
        User user = userRepo.findById(req.getUserId())
                .orElseThrow(() -> new ResourceNotFoundException("User", "id", req.getUserId()));
        a.setUser(user);
        a.setAction(req.getAction());
        a.setTimestamp(LocalDateTime.now());
        return a;
    }

    public AuditLogResponse toResponse(AuditLog a) {
        return new AuditLogResponse(a.getAuditId(), a.getUser().getUserId(), a.getAction(), a.getTimestamp());
    }
}
