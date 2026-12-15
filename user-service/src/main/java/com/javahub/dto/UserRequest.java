package com.javahub.dto;

import com.javahub.validation.ValidationUser;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import lombok.Data;

@Data
@ValidationUser
public class UserRequest {

    @NotBlank(message = "Name is required")
    private String fullName;

    
    private String email;

    private String phone;

    
    private String password;

    @NotNull(message = "Role is required")
    private String role;
}
