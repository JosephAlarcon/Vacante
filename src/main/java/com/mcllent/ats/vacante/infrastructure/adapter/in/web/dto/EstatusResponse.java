package com.mcllent.ats.vacante.infrastructure.adapter.in.web.dto;

public record EstatusResponse(
    Integer idEstatus,
    String nombre,
    Boolean esEstadoFinal
) {}