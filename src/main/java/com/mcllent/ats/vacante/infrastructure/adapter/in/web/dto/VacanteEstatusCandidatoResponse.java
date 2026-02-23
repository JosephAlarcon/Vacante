package com.mcllent.ats.vacante.infrastructure.adapter.in.web.dto;

import java.time.LocalDateTime;

public record VacanteEstatusCandidatoResponse(
    Integer idVacanteCandidato,
    Integer idVacante,
    Integer idCandidato,
    String nombreCandidato,
    String estadoActual,
    String email,
    String telefono,
    String cvUrl,
    LocalDateTime fechaUltimoEstatus,
    Boolean enProceso,
    LocalDateTime fechaAsignacion
) {}