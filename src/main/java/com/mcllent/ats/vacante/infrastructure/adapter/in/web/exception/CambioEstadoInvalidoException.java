package com.mcllent.ats.vacante.infrastructure.adapter.in.web.exception;

public class CambioEstadoInvalidoException extends RuntimeException{
	
	private static final long serialVersionUID = 1L;
	
	public CambioEstadoInvalidoException(String mensaje) {
        super(mensaje);
    }


}
