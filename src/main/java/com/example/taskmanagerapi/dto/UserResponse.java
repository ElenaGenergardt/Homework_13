package com.example.taskmanagerapi.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class UserResponse {
    private Long id;
    private String username;
    private String role;
    private Boolean enabled;
    private LocalDateTime createdAt;
    private int taskCount;
}
