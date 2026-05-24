package com.example.taskservice.dto;

public record TaskResponse(Long id, String title, String description, Long userId) {
}
