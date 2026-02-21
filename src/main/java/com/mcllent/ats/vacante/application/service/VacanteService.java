package com.mcllent.ats.vacante.application.service;

import com.mcllent.ats.vacante.domain.model.Vacante;
import com.mcllent.ats.vacante.domain.port.out.VacanteRepositoryPort;
import com.mcllent.ats.vacante.infrastructure.adapter.in.web.dto.RequestSiglas;

public class VacanteService {

	private final VacanteRepositoryPort vacantePort;
	
	public VacanteService(VacanteRepositoryPort vacantePort) {
		this.vacantePort = vacantePort;
	}
	
	public Vacante crear(Vacante vacante, RequestSiglas siglas) {
		return vacantePort.crear(vacante, siglas);
	}
	
	public Vacante actualizar(Vacante vacante) {  
		return vacantePort.actualizar(vacante);
	}
	
	public Vacante cambiarEstado(Long idVacante, Integer nuevoEstado) {
	    return vacantePort.cambiarEstado(idVacante, nuevoEstado);
	}
	
	public Vacante obtenerPorId(Long id) {
        return vacantePort.findById(id).orElseThrow();
    }
	
	public void deshabilitarVacante(Long id) {
	    vacantePort.deshabilitarVacante(id);
	}
	
}
