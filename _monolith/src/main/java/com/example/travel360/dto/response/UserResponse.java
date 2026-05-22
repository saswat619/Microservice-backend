package com.example.travel360.dto.response;

import com.example.travel360.entity.User;

public class UserResponse {
    private Long userId;
    private String name;
    private User.Role role;
    private String email;
    private String phone;
    private String companyName;

    public UserResponse() {}

    public UserResponse(Long userId, String name, User.Role role, String email, String phone) {
        this.userId = userId;
        this.name = name;
        this.role = role;
        this.email = email;
        this.phone = phone;
    }

    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public User.Role getRole() { return role; }
    public void setRole(User.Role role) { this.role = role; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
    public String getCompanyName() { return companyName; }
    public void setCompanyName(String companyName) { this.companyName = companyName; }
}
