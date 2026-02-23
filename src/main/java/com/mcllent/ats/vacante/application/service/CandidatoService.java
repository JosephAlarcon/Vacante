package com.mcllent.ats.vacante.application.service;

import java.util.List;

import com.mcllent.ats.vacante.domain.model.Candidato;
import com.mcllent.ats.vacante.domain.model.VacanteEstatusCandidato;
import com.mcllent.ats.vacante.domain.port.out.CandidatoRepositoryPort;

public class CandidatoService {
    
    private final CandidatoRepositoryPort candidatoPort;
    
    public CandidatoService(CandidatoRepositoryPort candidatoPort) {
        this.candidatoPort = candidatoPort;
    }
    
    public VacanteEstatusCandidato asignarCandidatoAVacante(Integer idCandidato, Integer idVacante) {
        return candidatoPort.asignarCandidatoAVacante(idCandidato, idVacante);
    }
    
    public VacanteEstatusCandidato cambiarEstadoCandidato(
        Integer idVacanteCandidato, 
        Integer idNuevoEstatus,
        String motivo
    ) {
        return candidatoPort.cambiarEstadoCandidato(idVacanteCandidato, idNuevoEstatus, motivo);
    }
    
    public void eliminarCandidatoDeProceso(Integer idVacanteCandidato, String motivo) {
        candidatoPort.eliminarCandidatoDeProceso(idVacanteCandidato, motivo);
    }
    
    public void asignarCandidatoAPosicion(Integer idCandidato, Integer idPosicion) {
        candidatoPort.asignarCandidatoAPosicion(idCandidato, idPosicion);
    }
    
    public List<Candidato> buscarDisponiblesParaVacante(String term, Integer idVacante) {
        return candidatoPort.buscarDisponiblesParaVacante(term, idVacante);
    }
}