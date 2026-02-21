package com.mcllent.ats.vacante.infrastructure.adapter.in.web.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;

public record VacanteListResponseDto(
        Long idVacante,
        String ticket,
        String nombreVacante,
        String estadoVacante,
        String tipoPosicion,
        String tipoVacante,
        Boolean statusPublicada,
        String nombreCliente,
        Integer idEmpresaContratante,
        String responsable,
        LocalDate fechaLimite,
        LocalDateTime fechaCreacion,
        Integer numeroPosiciones
) {
}
