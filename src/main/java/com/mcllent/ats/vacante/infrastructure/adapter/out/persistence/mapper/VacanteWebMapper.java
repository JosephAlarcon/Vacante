package com.mcllent.ats.vacante.infrastructure.adapter.out.persistence.mapper;

import com.mcllent.ats.vacante.domain.model.*;
import com.mcllent.ats.vacante.infrastructure.adapter.in.web.dto.*;

public class VacanteWebMapper {

    private VacanteWebMapper() {}
    
    public static VacanteConsultaResponse toVacanteDto(VacanteMj v) {
        return new VacanteConsultaResponse(
                v.id(),
                v.ticket(),
                v.nombreVacante(),
                v.estatusVacanteNombre(),
                v.tipoPosicionNombre(),
                v.tipoVacanteNombre(),
                v.statusPublicada(),
                v.nombreCliente(),
                v.idEmpresaContratante() != null ? v.idEmpresaContratante().intValue() : null,
                v.usuarioResponsableNombre(),
                v.fechaLimite(),
                v.fechaCreacion(),
                v.numeroPosiciones(),                
                v.idCliente(),
                v.idTipoPosicion(),
                v.idTipoVacante(),
                v.idEstatusVacante(),
                v.idUsuarioResponsable(),                
                v.nombreArea(),
                v.perfilSolicitado(),
                v.tiempoExperiencia(),
                v.nombreCliente(),
                v.tecnologias(),
                v.herramientas(),
                v.funciones(),
                v.certificaciones(),                
                v.horarioTrabajo(),
                v.lugarTrabajo(),
                v.modalidadTrabajo(),
                v.duracionContrato(),              
                v.edadSugerida(),
                v.genero(),
                v.comentariosAdicionales(),
                v.tarifa(),
                v.esquemaContratacion(),
                v.tipoRequerimiento(),
                v.descRequerimientoPublicar(),
                v.publicarCampo(),
                v.fechaActualizacion(),
                v.formacion(),
                v.formacionComplementaria(),
                v.reingreso(),
                v.nombreProyecto(),
                v.descRequerimiento(),
                v.status(),
                null,
                null
        ); 
    }


}