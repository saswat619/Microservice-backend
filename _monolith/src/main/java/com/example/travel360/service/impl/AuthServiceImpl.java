package com.example.travel360.service.impl;

import com.example.travel360.dto.request.LoginRequest;
import com.example.travel360.dto.request.RegisterRequest;
import com.example.travel360.dto.response.AuthResponse;
import com.example.travel360.dto.response.UserResponse;
import com.example.travel360.entity.User;
import com.example.travel360.exception.BadRequestException;
import com.example.travel360.mapper.UserMapper;
import com.example.travel360.repository.UserRepository;
import com.example.travel360.security.JwtUtil;
import com.example.travel360.service.AuthService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.stereotype.Service;

/**
 * Handles registration (hashes password) and login (validates password, returns JWT).
 */
@Service
@Transactional(readOnly = true)
public class AuthServiceImpl implements AuthService {

    private static final Logger log = LoggerFactory.getLogger(AuthServiceImpl.class);
    private final UserRepository userRepo;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    public AuthServiceImpl(UserRepository userRepo, PasswordEncoder passwordEncoder, JwtUtil jwtUtil) {
        this.userRepo = userRepo;
        this.passwordEncoder = passwordEncoder;
        this.jwtUtil = jwtUtil;
    }
    @Transactional
    @Override
    public AuthResponse register(RegisterRequest req) {
        if (userRepo.existsByEmail(req.getEmail())) {
            throw new BadRequestException("Email already in use: " + req.getEmail());
        }
        User user = new User();
        user.setName(req.getName());
        user.setEmail(req.getEmail());
        user.setPhone(req.getPhone());
        user.setRole(req.getRole());
        user.setPassword(passwordEncoder.encode(req.getPassword()));
        user.setCompanyName(req.getCompanyName());

        User saved = userRepo.save(user);
        log.info("Registered user id={} email={} role={}", saved.getUserId(), saved.getEmail(), saved.getRole());

        String token = jwtUtil.generateToken(saved.getEmail(), saved.getRole().name());
        return new AuthResponse(token, UserMapper.toResponse(saved));
    }
    @Transactional
    @Override
    public AuthResponse login(LoginRequest req) {
        User user = userRepo.findByEmail(req.getEmail())
                .orElseThrow(() -> new BadRequestException("Invalid email or password"));

        // Allow login for legacy users without password (backward compat) or validate
        if (user.getPassword() != null && !user.getPassword().isEmpty()) {
            if (!passwordEncoder.matches(req.getPassword(), user.getPassword())) {
                throw new BadRequestException("Invalid email or password");
            }
        }

        String token = jwtUtil.generateToken(user.getEmail(), user.getRole().name());
        log.info("Login success for email={}", user.getEmail());
        return new AuthResponse(token, UserMapper.toResponse(user));
    }

    @Override
    public UserResponse getCurrentUser(String email) {
        User user = userRepo.findByEmail(email)
                .orElseThrow(() -> new BadRequestException("User not found"));
        return UserMapper.toResponse(user);
    }
}

