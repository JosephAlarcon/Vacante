package com.mcllent.ats.vacante.infrastructure.adapter.in.web.exception;

public class CandidatoYaAsignadoException extends RuntimeException {
    private static final long serialVersionUID = 1L;
    
    public CandidatoYaAsignadoException(Integer idCandidato, Integer idVacante) {
        super("El candidato con ID " + idCandidato + " ya está asignado a la vacante con ID " + idVacante);
    }
}