package com.mcllent.ats.vacante.infrastructure.adapter.in.web.dto;

public record AsignarCandidatoRequest(
    Integer idCandidato,
    Integer idVacante
) {}