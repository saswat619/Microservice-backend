package com.example.travel360.mapper;

import com.example.travel360.dto.request.NotificationRequest;
import com.example.travel360.dto.response.NotificationResponse;
import com.example.travel360.entity.Notification;
import com.example.travel360.entity.User;
import com.example.travel360.exception.ResourceNotFoundException;
import com.example.travel360.repository.UserRepository;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class NotificationMapper {

    private final UserRepository userRepo;

    public NotificationMapper(UserRepository userRepo) {
        this.userRepo = userRepo;
    }

    public Notification toEntity(NotificationRequest r) {
        Notification n = new Notification();
        User user = userRepo.findById(r.getUserId())
                .orElseThrow(() -> new ResourceNotFoundException("User", "id", r.getUserId()));
        n.setUser(user);
        n.setMessage(r.getMessage());
        n.setCategory(r.getCategory());
        n.setStatus(r.getStatus());
        n.setCreatedDate(LocalDateTime.now());
        return n;
    }

    public void copyToEntity(NotificationRequest r, Notification n) {
        User user = userRepo.findById(r.getUserId())
                .orElseThrow(() -> new ResourceNotFoundException("User", "id", r.getUserId()));
        n.setUser(user);
        n.setMessage(r.getMessage());
        n.setCategory(r.getCategory());
        n.setStatus(r.getStatus());
    }

    public NotificationResponse toResponse(Notification n) {
        return new NotificationResponse(n.getNotificationId(), n.getUser().getUserId(), n.getMessage(),
                n.getCategory(), n.getStatus(), n.getCreatedDate());
    }
}
