package com.example.travel360.service;

import com.example.travel360.dto.request.NotificationRequest;
import com.example.travel360.dto.response.NotificationResponse;
import com.example.travel360.entity.Notification;
import com.example.travel360.exception.ResourceNotFoundException;
import com.example.travel360.repository.NotificationRepository;
import com.example.travel360.service.impl.NotificationServiceImpl;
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
class NotificationServiceImplTest {

    @Mock private NotificationRepository repo;
    @InjectMocks private NotificationServiceImpl service;

    private NotificationRequest req;
    private Notification entity;

    @BeforeEach
    void setUp() {
        req = new NotificationRequest();
        req.setUserId(1L);
        req.setMessage("Booking confirmed");
        req.setCategory(Notification.Category.BOOKING);
        req.setStatus(Notification.Status.UNREAD);

        entity = new Notification();
        entity.setNotificationId(1L);
        entity.setUserId(1L);
        entity.setMessage("Booking confirmed");
        entity.setCategory(Notification.Category.BOOKING);
        entity.setStatus(Notification.Status.UNREAD);
        entity.setCreatedDate(LocalDateTime.now());
    }

    @Test
    void create_success() {
        when(repo.save(any(Notification.class))).thenReturn(entity);
        NotificationResponse resp = service.create(req);
        assertThat(resp.getNotificationId()).isEqualTo(1L);
        assertThat(resp.getCategory()).isEqualTo(Notification.Category.BOOKING);
    }

    @Test
    void update_notFound_throws() {
        when(repo.findById(99L)).thenReturn(Optional.empty());
        assertThatThrownBy(() -> service.update(99L, req))
                .isInstanceOf(ResourceNotFoundException.class);
    }

    @Test
    void delete_success() {
        when(repo.existsById(1L)).thenReturn(true);
        service.delete(1L);
        verify(repo).deleteById(1L);
    }
}
