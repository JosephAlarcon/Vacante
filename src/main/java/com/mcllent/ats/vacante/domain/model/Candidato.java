package com.mcllent.ats.vacante.domain.model;

import java.time.LocalDateTime;

public record Candidato(
    Integer idCandidato,
    Integer idCliente,
    Integer idUsuarioCreo,
    String nombre,
    String apellidoPaterno,
    String apellidoMaterno,
    String email,
    String telefono,
    String cvUrl,
    Boolean status,
    Integer idEstatusCandidato,
    LocalDateTime fechaCreacion,
    LocalDateTime fechaActualizacion
) {
}
