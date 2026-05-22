package com.example.travel360.service.impl;

import com.example.travel360.dto.request.NotificationRequest;
import com.example.travel360.dto.response.NotificationResponse;
import com.example.travel360.entity.Notification;
import com.example.travel360.exception.ResourceNotFoundException;
import com.example.travel360.mapper.NotificationMapper;
import com.example.travel360.repository.NotificationRepository;
import com.example.travel360.service.NotificationService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.stereotype.Service;

@Service
@Transactional(readOnly = true)
public class NotificationServiceImpl implements NotificationService {

    private static final Logger log = LoggerFactory.getLogger(NotificationServiceImpl.class);
    private final NotificationRepository repo;
    private final NotificationMapper mapper;

    public NotificationServiceImpl(NotificationRepository repo, NotificationMapper mapper) {
        this.repo = repo;
        this.mapper = mapper;
    }
    @Transactional
    @Override
    public NotificationResponse create(NotificationRequest req) {
        Notification saved = repo.save(mapper.toEntity(req));
        log.info("Created notification id={}", saved.getNotificationId());
        return mapper.toResponse(saved);
    }
    @Transactional
    @Override
    public NotificationResponse update(Long id, NotificationRequest req) {
        Notification n = repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Notification", "id", id));
        mapper.copyToEntity(req, n);
        Notification saved = repo.save(n);
        log.info("Updated notification id={}", id);
        return mapper.toResponse(saved);
    }

    @Override
    public NotificationResponse getById(Long id) {
        Notification n = repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Notification", "id", id));
        return mapper.toResponse(n);
    }

    @Override
    public Page<NotificationResponse> getAll(Pageable pageable) {
        return repo.findAll(pageable).map(mapper::toResponse);
    }
    @Transactional
    @Override
    public void delete(Long id) {
        if (!repo.existsById(id)) throw new ResourceNotFoundException("Notification", "id", id);
        repo.deleteById(id);
        log.info("Deleted notification id={}", id);
    }
}
