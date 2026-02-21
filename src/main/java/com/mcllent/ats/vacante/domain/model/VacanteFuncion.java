package com.mcllent.ats.vacante.domain.model;
import java.time.LocalDateTime;

public record VacanteFuncion(
		Long id,
		Long idVacante,
		String descripcion,
		String status,
		LocalDateTime fechaCreacion
		) {}
