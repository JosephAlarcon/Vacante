package com.mcllent.ats.vacante.domain.model;
import java.time.LocalDateTime;

public record VacanteExperiencia(
		Long id,
		Long idVacante,
		String tipo,
		String descripcion,
		String status,
		LocalDateTime fechaCreacion
		) {}
