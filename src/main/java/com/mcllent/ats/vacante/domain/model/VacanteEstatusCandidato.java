package com.mcllent.ats.vacante.domain.model;

import java.time.LocalDateTime;

public record VacanteEstatusCandidato(
    Integer idVacanteCandidato,
    Integer idVacante,
    Integer idCandidato,
    Integer idEstatusCandidato,
    String email,
    String telefono,
    String cvUrl,
    LocalDateTime fechaUltimoEstatus,
    Boolean status,
    LocalDateTime fechaCreacion,
    LocalDateTime fechaActualizacion
) {
}