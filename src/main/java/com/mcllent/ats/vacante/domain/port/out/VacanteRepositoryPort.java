package com.mcllent.ats.vacante.domain.port.out;


import java.util.Optional;

import com.mcllent.ats.vacante.domain.model.Vacante;
import com.mcllent.ats.vacante.infrastructure.adapter.in.web.dto.RequestSiglas;

public interface VacanteRepositoryPort {
	
	Vacante crear(Vacante request, RequestSiglas siglas);
	Vacante actualizar(Vacante vacante);
	Vacante cambiarEstado(Long idVacante, Integer nuevoEstadoId);
	Optional<Vacante> findById(Long id);
	void deshabilitarVacante(Long id);
    
}
