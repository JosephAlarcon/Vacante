package com.mcllent.ats.vacante.infrastructure.adapter.out.persistence.mapper;

import com.mcllent.ats.vacante.domain.model.Vacante;
import com.mcllent.ats.vacante.domain.model.VacanteSeleccion;
import com.mcllent.ats.vacante.infrastructure.adapter.in.web.dto.VacanteRequest;
import com.mcllent.ats.vacante.infrastructure.adapter.in.web.dto.VacanteResponse;
import com.mcllent.ats.vacante.infrastructure.adapter.in.web.dto.VacanteSeleccionRequest;
import com.mcllent.ats.vacante.infrastructure.adapter.out.persistence.entity.VacanteEntity;
import com.mcllent.ats.vacante.infrastructure.adapter.out.persistence.entity.VacanteSeleccionContratacionEntity;

public final class VacanteMapper {

    private VacanteMapper() {}

    public static Vacante toDomain(VacanteEntity e) {
        if (e == null) return null;

        VacanteSeleccion seleccionDominio = null;
        if (e.getSeleccion() != null) {
            VacanteSeleccionContratacionEntity s = e.getSeleccion();
            seleccionDominio = new VacanteSeleccion(
                s.getIdSeleccion(),
                s.getNumeroEntrevistas(),
                s.getModalidad(),
                s.getExamenPruebaTecnica(),
                s.getLimiteCobertura(),
                s.getCaracteristicasEquipoTrabajo(),
                s.getStatus(),
                s.getFechaCreacion(),
                s.getPublicarCampo(),
                null
            );
        }

        return new Vacante(
            e.getIdVacante(),
            e.getCliente() != null ? e.getCliente().getIdCliente().longValue() : null,
            e.getTipoPosicion() != null ? e.getTipoPosicion().getIdTipoPosicion().longValue() : null,
            e.getTipoVacante() != null ? e.getTipoVacante().getIdTipoVacante().longValue() : null,
            e.getEstatusVacante() != null ? e.getEstatusVacante().getIdEstatusVacante().longValue() : null,
            e.getNombreVacante(),
            e.getFormacion(),
            e.getFormacionComplementaria(),
            e.getEdadSugerida(),
            e.getGenero(),
            e.getTiempoExperiencia(),
            e.getHorarioTrabajo(),
            e.getModalidadTrabajo(),
            e.getLugarTrabajo(),
            e.getDuracionContrato(),
            e.getFechaLimite(),
            e.getReingreso(),
            e.getNombreArea(),
            e.getNombreProyecto(),
            e.getNumeroPosiciones(),
            e.getComentariosAdicionales(),
            e.getUsuario().getIdUsuario(),
            e.getIdUsuarioResponsable() != null ? e.getIdUsuarioResponsable().longValue() : null,
            e.getStatusPublicada(),
            e.getDescRequerimiento(),
            e.getFechaCreacion(),
            e.getFechaActualizacion(),
            e.getTicket(),
            e.getNombreCliente(),
            e.getIdEmpresaContratante(),
            e.getPublicarCampo(),
            String.valueOf(e.getTipoRequerimiento()),
            e.getDescRequerimientoPublicar(),
            e.getTecnologias(),
            e.getHerramientas(),
            e.getCertificaciones(),
            e.getFunciones(),
            e.getTarifa(),
            e.getEsquemaCotizacion(),
            e.getPerfilSolicitado(),
            seleccionDominio,
            e.getStatus(),
            null,
            null,
            null,
            null
        );
    }

    public static VacanteEntity toEntity(Vacante d) {
        if (d == null) return null;

        VacanteEntity e = new VacanteEntity();
        e.setIdVacante(d.idVacante());
        e.setNombreVacante(d.nombreVacante());
        e.setFormacion(d.formacion());
        e.setFormacionComplementaria(d.formacionComplementaria());
        e.setEdadSugerida(d.edadSugerida());
        e.setGenero(d.genero());
        e.setTiempoExperiencia(d.tiempoExperiencia());
        e.setHorarioTrabajo(d.horarioTrabajo());
        e.setModalidadTrabajo(d.modalidadTrabajo());
        e.setLugarTrabajo(d.lugarTrabajo());
        e.setDuracionContrato(d.duracionContrato());
        e.setFechaLimite(d.fechaLimite());
        e.setReingreso(d.reingreso());
        e.setNombreArea(d.nombreArea());
        e.setNombreProyecto(d.nombreProyecto());
        e.setNumeroPosiciones(d.numeroPosiciones());
        e.setComentariosAdicionales(d.comentariosAdicionales());
        e.setIdUsuarioResponsable(d.idUsuarioResponsable().intValue());
        e.setStatusPublicada(d.statusPublicada());
        e.setDescRequerimiento(d.descRequerimiento());
        e.setFechaCreacion(d.fechaCreacion());
        e.setFechaActualizacion(d.fechaActualizacion());
        e.setTicket(d.ticket());
        e.setNombreCliente(d.nombreCliente());
        e.setIdEmpresaContratante(d.idEmpresaContratante());
        e.setPublicarCampo(d.publicarCampo());
        
        if (d.tipoRequerimiento() != null && !d.tipoRequerimiento().isEmpty()) {
            e.setTipoRequerimiento(Integer.parseInt(d.tipoRequerimiento()));
        } else {
            e.setTipoRequerimiento(0); 
        }        
        
        e.setDescRequerimientoPublicar(d.descRequerimientoPublicar());
        e.setTecnologias(d.tecnologias());
        e.setHerramientas(d.herramientas());
        e.setCertificaciones(d.certificaciones());
        e.setFunciones(d.funciones());
        e.setTarifa(d.tarifa());
        e.setEsquemaCotizacion(d.esquemaContratacion());
        e.setStatus(d.status() != null ? d.status() : true);
        
        if (d.seleccion() != null) {
            VacanteSeleccionContratacionEntity s = new VacanteSeleccionContratacionEntity();
            s.setIdSeleccion(d.seleccion().idSeleccion());
            s.setNumeroEntrevistas(d.seleccion().numeroEntrevistas());
            s.setModalidad(d.seleccion().modalidad());
            s.setExamenPruebaTecnica(d.seleccion().examenPruebaTecnica());
            s.setLimiteCobertura(d.seleccion().limiteCobertura());
            s.setCaracteristicasEquipoTrabajo(d.seleccion().caracteristicasEquipoTrabajo());
            s.setStatus(d.seleccion().status());
            s.setFechaCreacion(d.seleccion().fechaCreacion());
            s.setPublicarCampo(d.seleccion().publicarCampo());
            s.setVacante(e);
            e.setSeleccion(s);
        }

        return e;
    }
    
    public static Vacante requestToDomain(VacanteRequest e) {
        if (e == null) return null;

        VacanteSeleccion seleccionDominio = null;
        if (e.seleccion() != null) {
            
            seleccionDominio = new VacanteSeleccion(
                e.seleccion().idSeleccion(),
                e.seleccion().numeroEntrevistas(),
                e.seleccion().modalidad(),
                e.seleccion().examenPruebaTecnica(),
                e.seleccion().limiteCobertura(),
                e.seleccion().caracteristicasEquipoTrabajo(),
                e.seleccion().status(),
                e.seleccion().fechaCreacion(),
                e.seleccion().publicarCampo(),
                null
            );
        }

        return new Vacante(
            e.idVacante() != null ? e.idVacante().longValue() : null,
            e.idCliente() != null ? e.idCliente().longValue() : null,
            e.idTipoPosicion() != null ? e.idTipoPosicion().longValue() : null,
            e.idTipoVacante() != null ? e.idTipoVacante().longValue() : null,
            e.idEstatusVacante() != null ? e.idEstatusVacante().longValue() : null,
            e.nombreVacante(),
            e.formacion(),
            e.formacionComplementaria(),
            e.edadSugerida(),
            e.genero(),
            e.tiempoExperiencia(),
            e.horarioTrabajo(),
            e.modalidadTrabajo(),
            e.lugarTrabajo(),
            e.duracionContrato(),
            e.fechaLimite(),
            e.reingreso(),
            e.nombreArea(),
            e.nombreProyecto(),
            e.numeroPosiciones(),
            e.comentariosAdicionales(),
            e.idUsuarioCreo() != null ? e.idUsuarioCreo().longValue() : 0L,
            e.idUsuarioResponsable() != null ? e.idUsuarioResponsable().longValue() : 0L,
            e.statusPublicada(),
            e.descRequerimiento(),
            e.fechaCreacion(),
            e.fechaActualizacion(),
            e.ticket(),
            e.nombreCliente(),
            e.idEmpresaContratante(),
            e.publicarCampo(),
            String.valueOf(e.tipoRequerimiento()),
            e.descRequerimientoPublicar(),
            e.tecnologias(),
            e.herramientas(),
            e.certificaciones(),
            e.funciones(),
            e.tarifa(),
            e.esquemaCotizacion(),
            e.perfilSolicitado(),
            seleccionDominio,
            e.status(),
            null,
            null,
            null,
            null
        );
    }
    
    public static VacanteResponse domainToRequest(Vacante e) {
        if (e == null) return null;

        VacanteSeleccionRequest seleccion = null;
        if (e.seleccion() != null) {
            
            seleccion = new VacanteSeleccionRequest(
                e.seleccion().idSeleccion(),
                e.seleccion().numeroEntrevistas(),
                e.seleccion().modalidad(),
                e.seleccion().examenPruebaTecnica(),
                e.seleccion().limiteCobertura(),
                e.seleccion().caracteristicasEquipoTrabajo(),
                e.seleccion().status(),
                e.seleccion().fechaCreacion(),
                e.seleccion().publicarCampo()
            );
        }

        return new VacanteResponse(
            e.idVacante() != null ? e.idVacante() : null,
            e.idCliente() != null ? e.idCliente().intValue() : null,
            e.idTipoPosicion() != null ? e.idTipoPosicion().intValue() : null,
            e.idTipoVacante() != null ? e.idTipoVacante().intValue() : null,
            e.idEstatusVacante() != null ? e.idEstatusVacante().intValue() : null,
            e.nombreVacante(),
            e.formacion(),
            e.formacionComplementaria(),
            e.edadSugerida(),
            e.genero(),
            e.tiempoExperiencia(),
            e.horarioTrabajo(),
            e.modalidadTrabajo(),
            e.lugarTrabajo(),
            e.duracionContrato(),
            e.fechaLimite(),
            e.reingreso(),
            e.nombreArea(),
            e.nombreProyecto(),
            e.numeroPosiciones(),
            e.comentariosAdicionales(),
            e.idUsuario().intValue(),
            e.idUsuarioResponsable().intValue(),
            e.statusPublicada(),
            e.descRequerimiento(),
            e.fechaCreacion(),
            e.fechaActualizacion(),
            e.ticket(),
            e.nombreCliente(),
            e.idEmpresaContratante(),
            e.publicarCampo(),
            Integer.parseInt(e.tipoRequerimiento()),
            e.descRequerimientoPublicar(),
            e.tecnologias(),
            e.herramientas(),
            e.certificaciones(),
            e.funciones(),
            e.tarifa(),
            e.esquemaContratacion(),
            e.perfilSolicitado(),
            e.status(),
            seleccion
        );
    }
}