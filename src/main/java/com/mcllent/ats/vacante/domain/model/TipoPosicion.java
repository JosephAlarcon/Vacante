package com.mcllent.ats.vacante.domain.model;
import java.time.LocalDateTime;

public record TipoPosicion(
		Long id,
		Long idCliente,
		String nombre,
		Boolean status,
		LocalDateTime fechaCreacion,
		LocalDateTime fechaActualizacion
		) {}
