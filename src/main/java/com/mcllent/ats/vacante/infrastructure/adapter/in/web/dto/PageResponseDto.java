package com.mcllent.ats.vacante.infrastructure.adapter.in.web.dto;

import java.util.List;

public record PageResponseDto<T>(
        List<T> content,
        Integer pageNumber,
        Integer pageSize,
        Long totalElements,
        Integer totalPages,
        Boolean first,
        Boolean last
) {
}
