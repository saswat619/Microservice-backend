package com.travel360.notification.dto;

import com.travel360.notification.entity.Notification;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class NotificationRequest {
    @NotNull
    private Long userId;
    @NotBlank
    private String message;
    private Notification.Category category;
}
