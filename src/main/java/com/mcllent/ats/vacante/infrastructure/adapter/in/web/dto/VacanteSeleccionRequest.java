package com.mcllent.ats.vacante.infrastructure.adapter.in.web.dto;

import java.time.LocalDateTime;

public record VacanteSeleccionRequest(
		 	Integer idSeleccion,
		 	Integer numeroEntrevistas,
		    String modalidad,
		    String examenPruebaTecnica,
		    String limiteCobertura,
		    String caracteristicasEquipoTrabajo,
		    Boolean status,
		    LocalDateTime fechaCreacion,
		    Boolean publicarCampo
		) {
}
