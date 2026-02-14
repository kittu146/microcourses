package com.microcourses.microcourses.dto;

import lombok.Data;

@Data
public class RegisterRequest {
    private String username;
    private String password;
    private String role; // "LEARNER", "CREATOR", "ADMIN"
}
