package com.mcllent.ats.vacante.infrastructure.adapter.in.web.dto;

public record AsignarPosicionRequest(
    Integer idCandidato,
    Integer idPosicion
) {}