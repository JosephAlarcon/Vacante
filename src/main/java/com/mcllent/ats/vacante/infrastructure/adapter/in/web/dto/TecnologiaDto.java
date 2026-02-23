package com.mcllent.ats.vacante.infrastructure.adapter.in.web.dto;

public record TecnologiaDto(
		Long id,
		String tipo,
		String nombre,
		Boolean status
		) {}
