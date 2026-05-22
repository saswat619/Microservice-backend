package com.travel360.booking.client;

import com.travel360.booking.dto.NotificationRequest;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(name = "notification-service", fallback = NotificationClient.NotificationClientFallback.class)
public interface NotificationClient {

    @PostMapping("/api/v1/notifications")
    void sendNotification(@RequestBody NotificationRequest request);

    @Slf4j
    @org.springframework.stereotype.Component
    class NotificationClientFallback implements NotificationClient {
        @Override
        public void sendNotification(NotificationRequest request) {
            log.warn("Notification service unavailable. Skipping notification for userId={}. CB open.",
                    request.getUserId());
        }
    }
}
