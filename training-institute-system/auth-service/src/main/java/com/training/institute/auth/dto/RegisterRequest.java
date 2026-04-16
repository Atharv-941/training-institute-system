package com.training.institute.auth.dto;

import com.training.institute.auth.model.Role;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class RegisterRequest {
    private String username;
    private String password;
    private String email;
    private String mobileNumber;
    private String specialization;
    private Role role;
}
