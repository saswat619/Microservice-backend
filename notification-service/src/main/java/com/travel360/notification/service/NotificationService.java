package com.travel360.notification.service;

import com.travel360.notification.dto.NotificationRequest;
import com.travel360.notification.dto.NotificationResponse;
import com.travel360.notification.entity.Notification;
import com.travel360.notification.repository.NotificationRepository;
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
public class NotificationService {

    private final NotificationRepository notificationRepository;

    @Transactional
    public NotificationResponse create(NotificationRequest req) {
        Notification notification = Notification.builder()
                .userId(req.getUserId())
                .message(req.getMessage())
                .category(req.getCategory() != null ? req.getCategory() : Notification.Category.SYSTEM)
                .status(Notification.Status.UNREAD)
                .build();
        Notification saved = notificationRepository.save(notification);
        log.info("Created notification id={}", saved.getNotificationId());
        return toResponse(saved);
    }

    @Transactional
    public NotificationResponse markRead(Long id) {
        Notification n = getEntity(id);
        n.setStatus(Notification.Status.READ);
        Notification saved = notificationRepository.save(n);
        log.info("Marked notification id={} as READ", id);
        return toResponse(saved);
    }

    public NotificationResponse getById(Long id) {
        return toResponse(getEntity(id));
    }

    public Page<NotificationResponse> getAll(Pageable pageable) {
        return notificationRepository.findAll(pageable).map(this::toResponse);
    }

    public Page<NotificationResponse> getByUserId(Long userId, Pageable pageable) {
        return notificationRepository.findByUserId(userId, pageable).map(this::toResponse);
    }

    @Transactional
    public void delete(Long id) {
        if (!notificationRepository.existsById(id)) throw new IllegalArgumentException("Notification not found: " + id);
        notificationRepository.deleteById(id);
        log.info("Deleted notification id={}", id);
    }

    private Notification getEntity(Long id) {
        return notificationRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Notification not found: " + id));
    }

    private NotificationResponse toResponse(Notification n) {
        return NotificationResponse.builder()
                .notificationId(n.getNotificationId())
                .userId(n.getUserId())
                .message(n.getMessage())
                .category(n.getCategory().name())
                .status(n.getStatus().name())
                .createdAt(n.getCreatedAt())
                .build();
    }
}
