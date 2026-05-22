package com.example.travel360.service.impl;

import com.example.travel360.dto.request.UserRequest;
import com.example.travel360.dto.response.UserResponse;
import com.example.travel360.entity.User;
import com.example.travel360.exception.BadRequestException;
import com.example.travel360.exception.ResourceNotFoundException;
import com.example.travel360.mapper.UserMapper;
import com.example.travel360.repository.UserRepository;
import com.example.travel360.service.AuditLogService;
import com.example.travel360.service.UserService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.stereotype.Service;

@Service
@Transactional(readOnly = true)
public class UserServiceImpl implements UserService {

    private static final Logger log = LoggerFactory.getLogger(UserServiceImpl.class);
    private final UserRepository repo;
    private final PasswordEncoder passwordEncoder;
    private final AuditLogService auditLogService;

    public UserServiceImpl(UserRepository repo, PasswordEncoder passwordEncoder, AuditLogService auditLogService) {
        this.repo = repo;
        this.passwordEncoder = passwordEncoder;
        this.auditLogService = auditLogService;
    }

    @Transactional
    @Override
    public UserResponse create(UserRequest req) {
        if (repo.existsByEmail(req.getEmail())) {
            throw new BadRequestException("Email already in use: " + req.getEmail());
        }
        User user = UserMapper.toEntity(req);
        if (req.getPassword() != null && !req.getPassword().isEmpty()) {
            user.setPassword(passwordEncoder.encode(req.getPassword()));
        }
        User saved = repo.save(user);
        log.info("Created user id={} email={}", saved.getUserId(), saved.getEmail());
        auditLogService.log(saved.getUserId(), "USER_CREATED");
        return UserMapper.toResponse(saved);
    }

    @Transactional
    @Override
    public UserResponse update(Long id, UserRequest req) {
        User existing = repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User", "id", id));
        if (!existing.getEmail().equals(req.getEmail()) && repo.existsByEmail(req.getEmail())) {
            throw new BadRequestException("Email already in use: " + req.getEmail());
        }
        UserMapper.copyToEntity(req, existing);
        if (req.getPassword() != null && !req.getPassword().isEmpty()) {
            existing.setPassword(passwordEncoder.encode(req.getPassword()));
        }
        User updated = repo.save(existing);
        log.info("Updated user id={}", id);
        return UserMapper.toResponse(updated);
    }

    @Override
    public UserResponse getById(Long id) {
        User u = repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User", "id", id));
        return UserMapper.toResponse(u);
    }

    @Override
    public Page<UserResponse> getAll(Pageable pageable) {
        return repo.findAll(pageable).map(UserMapper::toResponse);
    }

    @Transactional
    @Override
    public void delete(Long id) {
        if (!repo.existsById(id)) {
            throw new ResourceNotFoundException("User", "id", id);
        }
        repo.deleteById(id);
        log.info("Deleted user id={}", id);
    }
}
