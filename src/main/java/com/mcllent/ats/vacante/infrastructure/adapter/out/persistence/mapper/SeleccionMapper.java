package com.mcllent.ats.vacante.infrastructure.adapter.out.persistence.mapper;

import com.mcllent.ats.vacante.domain.model.VacanteSeleccion;
import com.mcllent.ats.vacante.infrastructure.adapter.out.persistence.entity.VacanteSeleccionContratacionEntity;

public final class SeleccionMapper {

    private SeleccionMapper() {}

    public static VacanteSeleccionContratacionEntity toDomain(VacanteSeleccion e) {
    	   if (e == null) return null;

           return new VacanteSeleccionContratacionEntity(
                e.idSeleccion(),
                e.numeroEntrevistas(),
                e.modalidad(),
                e.examenPruebaTecnica(),
                e.limiteCobertura(),
                e.caracteristicasEquipoTrabajo(),
                e.status(),
                e.fechaCreacion(),
                e.publicarCampo(),
                null
            );
    }
}