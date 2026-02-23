package com.mcllent.ats.vacante.infrastructure.adapter.in.web.dto;

public record CambiarEstadoCandidatoRequest(
    Integer idNuevoEstatus,
    String motivo
) {}