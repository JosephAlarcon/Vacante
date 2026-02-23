package com.mcllent.ats.vacante.domain.model;
import java.time.LocalDateTime;

public record VacanteTecnologia(
		Long id,
		Long idVacante,
		String tipo,
		String nombre,
		String status,
		LocalDateTime fechaCreacion
	) {

}
