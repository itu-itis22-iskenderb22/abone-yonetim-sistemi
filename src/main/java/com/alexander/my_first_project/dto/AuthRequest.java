package com.alexander.my_first_project.dto;

import lombok.Data;

@Data
public class AuthRequest {
    private String username;
    private String password;
}