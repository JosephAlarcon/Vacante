package com.mcllent.ats.vacante.domain.model;
import java.time.LocalDateTime;

public record Cliente(
		Long id,
		String nombreCliente,
		Boolean status,
		Boolean usaAreas,
		String descripcion,
		String rutaLogo,
		LocalDateTime fechaCreacion,
		LocalDateTime fechaActualizacion
		) {}

