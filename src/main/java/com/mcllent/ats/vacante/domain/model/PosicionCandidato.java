package com.mcllent.ats.vacante.domain.model;

import java.time.LocalDateTime;

public record PosicionCandidato(
    Integer idPosicionCandidato,
    Integer idPosicion,
    Integer idCandidato,
    String comentarios,
    Boolean status,
    LocalDateTime fechaCreacion,
    LocalDateTime fechaActualizacion
) {}