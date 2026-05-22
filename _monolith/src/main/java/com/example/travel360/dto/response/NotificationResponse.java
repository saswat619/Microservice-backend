package com.example.travel360.dto.response;

import com.example.travel360.entity.Notification;
import java.time.LocalDateTime;

public class NotificationResponse {
    private Long notificationId;
    private Long userId;
    private String message;
    private Notification.Category category;
    private Notification.Status status;
    private LocalDateTime createdDate;

    public NotificationResponse() {}

    public NotificationResponse(Long notificationId, Long userId, String message,
                                Notification.Category category, Notification.Status status,
                                LocalDateTime createdDate) {
        this.notificationId = notificationId;
        this.userId = userId;
        this.message = message;
        this.category = category;
        this.status = status;
        this.createdDate = createdDate;
    }

    public Long getNotificationId() { return notificationId; }
    public void setNotificationId(Long notificationId) { this.notificationId = notificationId; }
    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }
    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }
    public Notification.Category getCategory() { return category; }
    public void setCategory(Notification.Category category) { this.category = category; }
    public Notification.Status getStatus() { return status; }
    public void setStatus(Notification.Status status) { this.status = status; }
    public LocalDateTime getCreatedDate() { return createdDate; }
    public void setCreatedDate(LocalDateTime createdDate) { this.createdDate = createdDate; }
}
