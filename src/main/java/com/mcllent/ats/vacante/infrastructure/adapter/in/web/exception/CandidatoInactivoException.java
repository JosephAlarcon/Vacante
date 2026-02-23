package com.mcllent.ats.vacante.infrastructure.adapter.in.web.exception;

public class CandidatoInactivoException extends RuntimeException {
    private static final long serialVersionUID = 1L;
    
    public CandidatoInactivoException(Integer idCandidato) {
        super("El candidato con ID " + idCandidato + " está inactivo y no puede ser asignado a una vacante");
    }
}