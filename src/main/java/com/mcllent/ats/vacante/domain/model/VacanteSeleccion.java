package com.mcllent.ats.vacante.domain.model;

import java.time.LocalDateTime;

import com.mcllent.ats.vacante.infrastructure.adapter.out.persistence.entity.VacanteEntity;

public record VacanteSeleccion(
    Integer idSeleccion,
    Integer numeroEntrevistas,
    String modalidad,
    String examenPruebaTecnica,
    String limiteCobertura,
    String caracteristicasEquipoTrabajo,
    Boolean status,
    LocalDateTime fechaCreacion,
    Boolean publicarCampo,
    VacanteEntity vacante
) {
}