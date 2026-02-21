package com.mcllent.ats.vacante.infrastructure.adapter.in.web.dto;

import java.time.LocalDateTime;

public record ApiResponseDto<T>(
        boolean success,
        String message,
        T data,
        LocalDateTime time
) {

    public ApiResponseDto(boolean success, String message, T data) {
        this(success, message, data, LocalDateTime.now());
    }
}
