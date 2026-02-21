package com.mcllent.ats.vacante.domain.model;

import java.time.LocalDateTime;

public record EstatusCandidato(
    Integer idEstatusCandidato,
    Integer idCliente,
    String nombre,
    Boolean esEstadoFinal,
    Boolean status,
    LocalDateTime fechaCreacion,
    LocalDateTime fechaActualizacion
) {
}