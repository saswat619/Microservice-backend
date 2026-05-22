package com.example.travel360.mapper;

import com.example.travel360.dto.request.UserRequest;
import com.example.travel360.dto.response.UserResponse;
import com.example.travel360.entity.User;

public final class UserMapper {

    private UserMapper() {}

    public static User toEntity(UserRequest req) {
        User u = new User();
        u.setName(req.getName());
        u.setRole(req.getRole());
        u.setEmail(req.getEmail());
        u.setPhone(req.getPhone());
        u.setCompanyName(req.getCompanyName());
        return u;
    }

    public static void copyToEntity(UserRequest req, User u) {
        u.setName(req.getName());
        u.setRole(req.getRole());
        u.setEmail(req.getEmail());
        u.setPhone(req.getPhone());
        u.setCompanyName(req.getCompanyName());
    }

    public static UserResponse toResponse(User u) {
        UserResponse resp = new UserResponse(u.getUserId(), u.getName(), u.getRole(), u.getEmail(), u.getPhone());
        resp.setCompanyName(u.getCompanyName());
        return resp;
    }
}
