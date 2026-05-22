package com.travel360.user.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.hateoas.RepresentationModel;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserResponse extends RepresentationModel<UserResponse> {
    private Long userId;
    private String name;
    private String email;
    private String role;
    private String phone;
    private String companyName;
    private LocalDateTime createdAt;
}
