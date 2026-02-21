package com.mcllent.ats.vacante.infrastructure.adapter.in.web.dto;

public record VacanteEstadoRequest(
		Long idVacante,
		Integer idEstadoNuevo,
		String motivo,	    
	    Boolean aceptarCambioCubierta
		
		) {

}
