package com.mcllent.ats.vacante.application.service;

import com.mcllent.ats.vacante.domain.model.Vacante;
import com.mcllent.ats.vacante.domain.port.out.VacanteRepositoryPort;
import com.mcllent.ats.vacante.infrastructure.adapter.in.web.dto.RequestSiglas;
import com.mcllent.ats.vacante.infrastructure.adapter.in.web.exception.VacanteNotFoundException;

public class VacanteService {

	private final VacanteRepositoryPort vacantePort;

	public VacanteService(VacanteRepositoryPort vacantePort) {
		this.vacantePort = vacantePort;
	}

	public Vacante crear(Vacante vacante, RequestSiglas siglas) {
		return vacantePort.crear(vacante, siglas);
	}

	public Vacante obtenerPorId(Long id) {
		return vacantePort.findById(id)
				.orElseThrow(() -> new VacanteNotFoundException("Vacante no encontrada con id: " + id));
	}

	public Vacante actualizar(Long id, Vacante datosNuevos) {
		if (!vacantePort.findById(id).isPresent()) {
			throw new VacanteNotFoundException("Vacante no encontrada con id: " + id);
		}
		return vacantePort.actualizar(datosNuevos);
	}

	public Vacante cambiarEstado(Long idVacante, Integer nuevoEstado) {
		return vacantePort.cambiarEstado(idVacante, nuevoEstado);
	}

	public void deshabilitarVacante(Long id) {
		vacantePort.deshabilitarVacante(id);
	}

}