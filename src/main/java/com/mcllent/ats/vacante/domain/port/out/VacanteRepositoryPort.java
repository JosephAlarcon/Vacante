package com.mcllent.ats.vacante.domain.port.out;

import java.util.Optional;

import com.mcllent.ats.vacante.domain.model.Vacante;
import com.mcllent.ats.vacante.infrastructure.adapter.in.web.dto.RequestSiglas;

public interface VacanteRepositoryPort {
	
	Optional<Vacante> findById(Long id);
	Vacante crear(Vacante request, RequestSiglas siglas);
	Vacante actualizar(Vacante vacante);
	Vacante cambiarEstado(Long idVacante, Integer nuevoEstadoId);
	void deshabilitarVacante(Long id);
	
}