package com.example.travel360.service;

import com.example.travel360.dto.request.UserRequest;
import com.example.travel360.dto.response.UserResponse;
import com.example.travel360.entity.User;
import com.example.travel360.exception.BadRequestException;
import com.example.travel360.exception.ResourceNotFoundException;
import com.example.travel360.repository.UserRepository;
import com.example.travel360.service.impl.UserServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.*;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UserServiceImplTest {

    @Mock private UserRepository repo;
    @InjectMocks private UserServiceImpl service;

    private UserRequest req;
    private User entity;

    @BeforeEach
    void setUp() {
        req = new UserRequest();
        req.setName("Alice");
        req.setRole(User.Role.TRAVELER);
        req.setEmail("alice@example.com");
        req.setPhone("9999999999");

        entity = new User(1L, "Alice", User.Role.TRAVELER, "alice@example.com", "9999999999");
    }

    @Test
    void create_success() {
        when(repo.existsByEmail(req.getEmail())).thenReturn(false);
        when(repo.save(any(User.class))).thenReturn(entity);

        UserResponse resp = service.create(req);

        assertThat(resp.getUserId()).isEqualTo(1L);
        assertThat(resp.getEmail()).isEqualTo("alice@example.com");
        verify(repo).save(any(User.class));
    }

    @Test
    void create_duplicateEmail_throws() {
        when(repo.existsByEmail(req.getEmail())).thenReturn(true);

        assertThatThrownBy(() -> service.create(req))
                .isInstanceOf(BadRequestException.class)
                .hasMessageContaining("Email already in use");
        verify(repo, never()).save(any());
    }

    @Test
    void update_success() {
        when(repo.findById(1L)).thenReturn(Optional.of(entity));
        when(repo.save(any(User.class))).thenReturn(entity);

        UserResponse resp = service.update(1L, req);

        assertThat(resp.getUserId()).isEqualTo(1L);
        verify(repo).save(entity);
    }

    @Test
    void update_notFound_throws() {
        when(repo.findById(99L)).thenReturn(Optional.empty());
        assertThatThrownBy(() -> service.update(99L, req))
                .isInstanceOf(ResourceNotFoundException.class);
    }

    @Test
    void getById_success() {
        when(repo.findById(1L)).thenReturn(Optional.of(entity));
        UserResponse resp = service.getById(1L);
        assertThat(resp.getName()).isEqualTo("Alice");
    }

    @Test
    void getById_notFound_throws() {
        when(repo.findById(99L)).thenReturn(Optional.empty());
        assertThatThrownBy(() -> service.getById(99L))
                .isInstanceOf(ResourceNotFoundException.class);
    }

    @Test
    void getAll_returnsPage() {
        Pageable pageable = PageRequest.of(0, 10);
        Page<User> page = new PageImpl<>(List.of(entity), pageable, 1);
        when(repo.findAll(pageable)).thenReturn(page);

        Page<UserResponse> result = service.getAll(pageable);

        assertThat(result.getTotalElements()).isEqualTo(1);
        assertThat(result.getContent().get(0).getEmail()).isEqualTo("alice@example.com");
    }

    @Test
    void delete_success() {
        when(repo.existsById(1L)).thenReturn(true);
        service.delete(1L);
        verify(repo).deleteById(1L);
    }

    @Test
    void delete_notFound_throws() {
        when(repo.existsById(99L)).thenReturn(false);
        assertThatThrownBy(() -> service.delete(99L))
                .isInstanceOf(ResourceNotFoundException.class);
    }
}
