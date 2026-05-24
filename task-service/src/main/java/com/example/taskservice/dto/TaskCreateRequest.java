package com.example.taskservice.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record TaskCreateRequest(
        @NotBlank(message = "title is required") String title,
        String description,
        @NotNull(message = "userId is required") Long userId
) {
}
