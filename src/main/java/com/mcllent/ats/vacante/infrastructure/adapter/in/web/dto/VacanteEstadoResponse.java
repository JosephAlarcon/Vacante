package com.mcllent.ats.vacante.infrastructure.adapter.in.web.dto;

public record VacanteEstadoResponse(
		Long idVacante,
	    String nombreVacante,
	    Integer idEstadoAnterior,
	    String nombreEstadoAnterior,
	    Integer idEstadoNuevo,
	    String nombreEstadoNuevo,
	    String motivo,
	    String mensaje,
	    Boolean requiereConfirmacion,
	    String mensajeConfirmacion
	    ) {

}
