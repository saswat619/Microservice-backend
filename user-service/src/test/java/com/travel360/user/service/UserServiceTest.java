package com.travel360.user.service;

import com.travel360.user.dto.UserRequest;
import com.travel360.user.dto.UserResponse;
import com.travel360.user.entity.User;
import com.travel360.user.repository.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UserServiceTest {

    @Mock private UserRepository userRepository;
    @Mock private PasswordEncoder passwordEncoder;

    @InjectMocks
    private UserService userService;

    private User user;

    @BeforeEach
    void setUp() {
        user = User.builder()
                .userId(1L)
                .name("Alice Smith")
                .email("alice@example.com")
                .password("encoded_pass")
                .role(User.Role.TRAVELER)
                .phone("9876543210")
                .build();
    }

    @Test
    void create_shouldSaveAndReturnUser() {
        UserRequest req = new UserRequest();
        req.setName("Alice Smith");
        req.setEmail("alice@example.com");
        req.setPassword("secret");
        req.setRole(User.Role.TRAVELER);
        req.setPhone("9876543210");

        when(userRepository.existsByEmail("alice@example.com")).thenReturn(false);
        when(passwordEncoder.encode("secret")).thenReturn("encoded_pass");
        when(userRepository.save(any(User.class))).thenReturn(user);

        UserResponse response = userService.create(req);

        assertThat(response.getUserId()).isEqualTo(1L);
        assertThat(response.getEmail()).isEqualTo("alice@example.com");
        assertThat(response.getRole()).isEqualTo("TRAVELER");
        verify(userRepository).save(any(User.class));
    }

    @Test
    void create_shouldThrowIfEmailAlreadyExists() {
        UserRequest req = new UserRequest();
        req.setEmail("alice@example.com");
        req.setPassword("secret");
        req.setRole(User.Role.TRAVELER);

        when(userRepository.existsByEmail("alice@example.com")).thenReturn(true);

        assertThatThrownBy(() -> userService.create(req))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("Email already exists");

        verify(userRepository, never()).save(any());
    }

    @Test
    void getById_shouldReturnUser() {
        when(userRepository.findById(1L)).thenReturn(Optional.of(user));

        UserResponse response = userService.getById(1L);

        assertThat(response.getUserId()).isEqualTo(1L);
        assertThat(response.getName()).isEqualTo("Alice Smith");
    }

    @Test
    void getById_shouldThrowWhenNotFound() {
        when(userRepository.findById(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> userService.getById(99L))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("User not found: 99");
    }

    @Test
    void getByEmail_shouldReturnUser() {
        when(userRepository.findByEmail("alice@example.com")).thenReturn(Optional.of(user));

        UserResponse response = userService.getByEmail("alice@example.com");

        assertThat(response.getEmail()).isEqualTo("alice@example.com");
    }

    @Test
    void update_shouldUpdateExistingUser() {
        UserRequest req = new UserRequest();
        req.setName("Alice Updated");
        req.setEmail("alice@example.com");
        req.setRole(User.Role.TRAVEL_AGENT);
        req.setPhone("1111111111");

        when(userRepository.findById(1L)).thenReturn(Optional.of(user));
        when(userRepository.save(any(User.class))).thenAnswer(inv -> inv.getArgument(0));

        UserResponse response = userService.update(1L, req);

        assertThat(response.getName()).isEqualTo("Alice Updated");
        assertThat(response.getRole()).isEqualTo("TRAVEL_AGENT");
    }

    @Test
    void delete_shouldDeleteUser() {
        when(userRepository.existsById(1L)).thenReturn(true);

        userService.delete(1L);

        verify(userRepository).deleteById(1L);
    }

    @Test
    void delete_shouldThrowWhenNotFound() {
        when(userRepository.existsById(99L)).thenReturn(false);

        assertThatThrownBy(() -> userService.delete(99L))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("User not found: 99");
    }
}
