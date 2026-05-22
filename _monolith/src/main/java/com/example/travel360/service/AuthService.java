package com.example.travel360.service;

import com.example.travel360.dto.request.LoginRequest;
import com.example.travel360.dto.request.RegisterRequest;
import com.example.travel360.dto.response.AuthResponse;
import com.example.travel360.dto.response.UserResponse;

public interface AuthService {
    AuthResponse register(RegisterRequest request);
    AuthResponse login(LoginRequest request);
    UserResponse getCurrentUser(String email);
}

