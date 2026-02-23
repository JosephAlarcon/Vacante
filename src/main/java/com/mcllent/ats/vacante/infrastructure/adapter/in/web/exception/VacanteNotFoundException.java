package com.mcllent.ats.vacante.infrastructure.adapter.in.web.exception;

public class VacanteNotFoundException extends RuntimeException {
	
	private static final long serialVersionUID = 1L;
	
	public VacanteNotFoundException(String message) {
		super(message);
	}

}