package com.mcllent.ats.vacante.infrastructure.adapter.in.web.dto;

public record CandidatoResponse(
    Integer idCandidato,
    String nombreCompleto,
    String email,
    String telefono,
    String cvUrl
) {}