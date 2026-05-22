package com.travel360.notification.controller;

import com.travel360.notification.dto.NotificationRequest;
import com.travel360.notification.dto.NotificationResponse;
import com.travel360.notification.service.NotificationService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/notifications")
@Tag(name = "Notifications", description = "Notification management endpoints")
@RequiredArgsConstructor
public class NotificationController {

    private final NotificationService notificationService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Create a notification")
    public NotificationResponse create(@Valid @RequestBody NotificationRequest req) {
        return notificationService.create(req);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get notification by ID")
    public NotificationResponse getById(@PathVariable Long id) {
        return notificationService.getById(id);
    }

    @GetMapping
    @Operation(summary = "Get all notifications (paginated)")
    public Page<NotificationResponse> getAll(Pageable pageable) {
        return notificationService.getAll(pageable);
    }

    @GetMapping("/user/{userId}")
    @Operation(summary = "Get notifications for a user")
    public Page<NotificationResponse> getByUserId(@PathVariable Long userId, Pageable pageable) {
        return notificationService.getByUserId(userId, pageable);
    }

    @PatchMapping("/{id}/read")
    @Operation(summary = "Mark notification as read")
    public NotificationResponse markRead(@PathVariable Long id) {
        return notificationService.markRead(id);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Delete a notification")
    public void delete(@PathVariable Long id) {
        notificationService.delete(id);
    }
}
