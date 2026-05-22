package com.example.travel360.dto.request;

import com.example.travel360.entity.Notification;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class NotificationRequest {

    @NotNull(message = "userId is required")
    private Long userId;

    @NotBlank(message = "message is required")
    @Size(max = 1000)
    private String message;

    @NotNull(message = "category is required")
    private Notification.Category category;

    @NotNull(message = "status is required")
    private Notification.Status status;

    public NotificationRequest() {}

    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }
    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }
    public Notification.Category getCategory() { return category; }
    public void setCategory(Notification.Category category) { this.category = category; }
    public Notification.Status getStatus() { return status; }
    public void setStatus(Notification.Status status) { this.status = status; }
}
