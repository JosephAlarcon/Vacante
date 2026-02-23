package com.mcllent.ats.vacante.domain.model;

import java.time.LocalDateTime;

public record VacantePosicion(
    Integer idPosicion,
    Integer idVacante,
    String nombrePosicion,
    String descripcion,
    Boolean status,
    LocalDateTime fechaCreacion,
    LocalDateTime fechaActualizacion
) {
}