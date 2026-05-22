package com.example.travel360.service;

import com.example.travel360.dto.request.UserRequest;
import com.example.travel360.dto.response.UserResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface UserService {
    UserResponse create(UserRequest request);
    UserResponse update(Long id, UserRequest request);
    UserResponse getById(Long id);
    Page<UserResponse> getAll(Pageable pageable);
    void delete(Long id);
}
