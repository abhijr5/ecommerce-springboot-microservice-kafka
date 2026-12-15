package com.javahub.dto;

import java.time.LocalDateTime;

import com.javahub.entity.UserRole;

import lombok.Data;

@Data
public class UserResponse {

    private Long id;

    private String fullName;

    private String email;

    private String phone;

    private UserRole role;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;
}