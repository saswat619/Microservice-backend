package com.travel360.notification.service;

import com.travel360.notification.dto.NotificationRequest;
import com.travel360.notification.dto.NotificationResponse;
import com.travel360.notification.entity.Notification;
import com.travel360.notification.repository.NotificationRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class NotificationServiceTest {

    @Mock
    private NotificationRepository notificationRepository;

    @InjectMocks
    private NotificationService notificationService;

    private Notification notification;

    @BeforeEach
    void setUp() {
        notification = Notification.builder()
                .notificationId(1L)
                .userId(5L)
                .message("Your booking has been confirmed.")
                .category(Notification.Category.BOOKING)
                .status(Notification.Status.UNREAD)
                .createdAt(LocalDateTime.now())
                .build();
    }

    @Test
    void create_shouldSaveAndReturnNotification() {
        NotificationRequest req = new NotificationRequest();
        req.setUserId(5L);
        req.setMessage("Your booking has been confirmed.");
        req.setCategory(Notification.Category.BOOKING);

        when(notificationRepository.save(any(Notification.class))).thenReturn(notification);

        NotificationResponse response = notificationService.create(req);

        assertThat(response.getNotificationId()).isEqualTo(1L);
        assertThat(response.getUserId()).isEqualTo(5L);
        assertThat(response.getStatus()).isEqualTo("UNREAD");
        assertThat(response.getCategory()).isEqualTo("BOOKING");
        verify(notificationRepository).save(any(Notification.class));
    }

    @Test
    void create_shouldDefaultCategoryToSystemWhenNull() {
        NotificationRequest req = new NotificationRequest();
        req.setUserId(5L);
        req.setMessage("System message");
        req.setCategory(null);

        Notification systemNotification = Notification.builder()
                .notificationId(2L)
                .userId(5L)
                .message("System message")
                .category(Notification.Category.SYSTEM)
                .status(Notification.Status.UNREAD)
                .build();

        when(notificationRepository.save(any(Notification.class))).thenReturn(systemNotification);

        NotificationResponse response = notificationService.create(req);

        assertThat(response.getCategory()).isEqualTo("SYSTEM");
    }

    @Test
    void getById_shouldReturnNotification() {
        when(notificationRepository.findById(1L)).thenReturn(Optional.of(notification));

        NotificationResponse response = notificationService.getById(1L);

        assertThat(response.getNotificationId()).isEqualTo(1L);
        assertThat(response.getMessage()).isEqualTo("Your booking has been confirmed.");
    }

    @Test
    void getById_shouldThrowWhenNotFound() {
        when(notificationRepository.findById(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> notificationService.getById(99L))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("Notification not found: 99");
    }

    @Test
    void markRead_shouldChangeStatusToRead() {
        when(notificationRepository.findById(1L)).thenReturn(Optional.of(notification));
        when(notificationRepository.save(any(Notification.class))).thenAnswer(inv -> inv.getArgument(0));

        NotificationResponse response = notificationService.markRead(1L);

        assertThat(response.getStatus()).isEqualTo("READ");
    }

    @Test
    void delete_shouldDeleteExistingNotification() {
        when(notificationRepository.existsById(1L)).thenReturn(true);

        notificationService.delete(1L);

        verify(notificationRepository).deleteById(1L);
    }

    @Test
    void delete_shouldThrowWhenNotFound() {
        when(notificationRepository.existsById(99L)).thenReturn(false);

        assertThatThrownBy(() -> notificationService.delete(99L))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("Notification not found: 99");
    }
}
