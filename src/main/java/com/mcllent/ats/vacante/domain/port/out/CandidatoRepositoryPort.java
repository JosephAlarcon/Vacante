package com.mcllent.ats.vacante.domain.port.out;

import com.mcllent.ats.vacante.domain.model.Candidato;
import com.mcllent.ats.vacante.domain.model.EstatusCandidato;
import com.mcllent.ats.vacante.domain.model.VacanteEstatusCandidato;

import java.util.List;
import java.util.Optional;

public interface CandidatoRepositoryPort {
    
    VacanteEstatusCandidato asignarCandidatoAVacante(Integer idCandidato, Integer idVacante);

    VacanteEstatusCandidato cambiarEstadoCandidato(
        Integer idVacanteCandidato, 
        Integer idNuevoEstatus,
        String motivo
    );

    void eliminarCandidatoDeProceso(Integer idVacanteCandidato, String motivo);

    void asignarCandidatoAPosicion(Integer idCandidato, Integer idPosicion);
    
    Optional<Candidato> findCandidatoById(Integer id);
    
    List<Candidato> buscarDisponiblesParaVacante(String term, Integer idVacante);
    
    Optional<EstatusCandidato> findEstatusById(Integer id);
    
    Optional<EstatusCandidato> findEstatusByNombre(String nombre);
    
    List<EstatusCandidato> findAllEstatus();
    
    List<VacanteEstatusCandidato> findByVacanteActivos(Integer idVacante);
    
    long countPosicionesOcupadas(Integer idVacante);
}