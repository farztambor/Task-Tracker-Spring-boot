package com.farz.tasks.domain.dto;

public record CustomErrorResponse(
        int status,
        String message,
        String details
) {
}
