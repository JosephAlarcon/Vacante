package com.mcllent.ats.vacante.infrastructure.adapter.out.persistence.mapper;

import com.mcllent.ats.vacante.domain.model.VacanteExperiencia;
import com.mcllent.ats.vacante.domain.model.VacanteFuncion;
import com.mcllent.ats.vacante.domain.model.VacanteHerramienta;
import com.mcllent.ats.vacante.domain.model.VacanteMj;
import com.mcllent.ats.vacante.domain.model.VacanteTecnologia;
import com.mcllent.ats.vacante.infrastructure.adapter.out.persistence.entity.ClienteEntityMj;
import com.mcllent.ats.vacante.infrastructure.adapter.out.persistence.entity.EstatusVacanteEntity;
import com.mcllent.ats.vacante.infrastructure.adapter.out.persistence.entity.TipoPosicionEntity;
import com.mcllent.ats.vacante.infrastructure.adapter.out.persistence.entity.TipoVacanteEntity;
import com.mcllent.ats.vacante.infrastructure.adapter.out.persistence.entity.UsuarioEntity;
import com.mcllent.ats.vacante.infrastructure.adapter.out.persistence.entity.VacanteEntityMj;
import com.mcllent.ats.vacante.infrastructure.adapter.out.persistence.entity.VacanteExperienciaEntity;
import com.mcllent.ats.vacante.infrastructure.adapter.out.persistence.entity.VacanteFuncionEntity;
import com.mcllent.ats.vacante.infrastructure.adapter.out.persistence.entity.VacanteHerramientaEntity;
import com.mcllent.ats.vacante.infrastructure.adapter.out.persistence.entity.VacanteTecnologiaEntity;

public final class VacantePersistenceMapper {

    private VacantePersistenceMapper() {}

    public static VacanteMj toVacanteDomain(VacanteEntityMj entity) {
        return new VacanteMj(
            entity.getId(), 
            entity.getCliente() != null ? entity.getCliente().getIdCliente() : null,
            entity.getTipoPosicion() != null ? entity.getTipoPosicion().getIdTipoPosicion() : null,
            entity.getTipoVacante() != null ? entity.getTipoVacante().getIdTipoVacante() : null,
            entity.getEstatusVacante() != null ? entity.getEstatusVacante().getIdEstatusVacante() : null,
            entity.getNombreVacante(),
            entity.getFormacion(),
            entity.getFormacionComplementaria(),
            entity.getEdadSugerida(),
            entity.getGenero(),
            entity.getTiempoExperiencia(),
            entity.getHorarioTrabajo(),
            entity.getModalidadTrabajo(),
            entity.getLugarTrabajo(),
            entity.getDuracionContrato(),
            entity.getFechaLimite(),
            entity.getReingreso(),
            entity.getNombreArea(),
            entity.getNombreProyecto(),
            entity.getNumeroPosiciones(),
            entity.getComentariosAdicionales(),
            entity.getUsuario() != null ? entity.getUsuario().getIdUsuario() : null,
            entity.getUsuarioResponsable() != null ? entity.getUsuarioResponsable().getIdUsuario() : null,
            entity.getStatusPublicada(),
            entity.getDescRequerimiento(),
            entity.getFechaCreacion(),
            entity.getFechaActualizacion(),
            entity.getTicket(),
            entity.getNombreCliente(),
            entity.getIdEmpresaContratante() != null ? entity.getIdEmpresaContratante().longValue() : null,
            entity.getPublicarCampo(), 
            entity.getTipoRequerimiento() != null ? entity.getTipoRequerimiento().toString() : null,            
            entity.getDescRequerimientoPublicar(),
            entity.getTecnologias(),
            entity.getHerramientas(),
            entity.getCertificaciones(),
            entity.getFunciones(),
            entity.getTarifa(),
            entity.getEsquemaContratacion(),
            entity.getPerfilSolicitado(),            
            // NOMBRES PARA EL CRUD COMPLETO
            entity.getTipoPosicion() != null ? entity.getTipoPosicion().getNombre() : null,
            entity.getTipoVacante() != null ? entity.getTipoVacante().getNombre() : null,
            entity.getEstatusVacante() != null ? entity.getEstatusVacante().getNombre() : null,
            entity.getUsuarioResponsable() != null ? entity.getUsuarioResponsable().getNombre() : null,
            entity.getStatus()
        );
    }

    // DOMAIN -> ENTITY
    public static VacanteEntityMj toEntity(VacanteMj v) {
        VacanteEntityMj e = new VacanteEntityMj();
        
        // CORRECCIÓN 2: Usar setId() si setIdVacante no existe
        e.setId(v.id()); 

        // --- Mapeo de Relaciones ---
        if (v.idCliente() != null) {
            ClienteEntityMj c = new ClienteEntityMj();
            c.setIdCliente(v.idCliente());
            e.setCliente(c);
        }

        if (v.idTipoPosicion() != null) {
            TipoPosicionEntity tp = new TipoPosicionEntity();
            tp.setIdTipoPosicion(v.idTipoPosicion());
            e.setTipoPosicion(tp);
        }

        if (v.idTipoVacante() != null) {
            TipoVacanteEntity tv = new TipoVacanteEntity();
            tv.setIdTipoVacante(v.idTipoVacante());
            e.setTipoVacante(tv);
        }

        if (v.idEstatusVacante() != null) {
            EstatusVacanteEntity ev = new EstatusVacanteEntity();
            ev.setIdEstatusVacante(v.idEstatusVacante());
            e.setEstatusVacante(ev);
        }

        if (v.idUsuario() != null) {
            UsuarioEntity u = new UsuarioEntity();
            u.setIdUsuario(v.idUsuario());
            e.setUsuario(u);
        }

        if (v.idUsuarioResponsable() != null) {
            UsuarioEntity ur = new UsuarioEntity();
            ur.setIdUsuario(v.idUsuarioResponsable());
            e.setUsuarioResponsable(ur);
        }

        // --- Mapeo de Campos Simples ---
        e.setNombreVacante(v.nombreVacante());
        e.setFormacion(v.formacion());
        e.setFormacionComplementaria(v.formacionComplementaria());
        e.setEdadSugerida(v.edadSugerida());
        e.setGenero(v.genero());
        e.setTiempoExperiencia(v.tiempoExperiencia());
        e.setHorarioTrabajo(v.horarioTrabajo());
        e.setModalidadTrabajo(v.modalidadTrabajo());
        e.setLugarTrabajo(v.lugarTrabajo());
        e.setDuracionContrato(v.duracionContrato());
        e.setFechaLimite(v.fechaLimite());
        e.setReingreso(v.reingreso());
        e.setNombreArea(v.nombreArea());
        e.setNombreProyecto(v.nombreProyecto());
        e.setNumeroPosiciones(v.numeroPosiciones());
        e.setComentariosAdicionales(v.comentariosAdicionales());
        e.setStatusPublicada(v.statusPublicada());
        e.setDescRequerimiento(v.descRequerimiento());
        e.setFechaCreacion(v.fechaCreacion());
        e.setFechaActualizacion(v.fechaActualizacion());
        e.setTicket(v.ticket());
        e.setNombreCliente(v.nombreCliente());
        
        // Conversión segura de Long a Integer si es necesario
        // Forma segura de asignar Long desde el Dominio a la Entidad
        if (v.idEmpresaContratante() != null) {
            // Si tu entidad recibe Long, le pasamos el valor directamente del record
            e.setIdEmpresaContratante(v.idEmpresaContratante());
        }
        e.setPublicarCampo(v.publicarCampo());
        
        // CORRECCIÓN 3: Convertir String de Dominio a Integer de Entidad
        if (v.tipoRequerimiento() != null) {
            try {
                e.setTipoRequerimiento(Integer.parseInt(v.tipoRequerimiento()));
            } catch (NumberFormatException ex) {
                e.setTipoRequerimiento(null);
            }
        }

        e.setDescRequerimientoPublicar(v.descRequerimientoPublicar());
        e.setTecnologias(v.tecnologias());
        e.setHerramientas(v.herramientas());
        e.setCertificaciones(v.certificaciones());
        e.setFunciones(v.funciones());
        e.setTarifa(v.tarifa());
        e.setEsquemaContratacion(v.esquemaContratacion());
        e.setPerfilSolicitado(v.perfilSolicitado());
        e.setStatus(v.status() != null ? v.status() : true);

        return e;
    }

    public static VacanteTecnologia toTecnologiaDomain(VacanteTecnologiaEntity entity) {
        return new VacanteTecnologia(entity.getId(), entity.getIdVacante(), entity.getTipo(), 
                                    entity.getNombre(), entity.getStatus(), entity.getFechaCreacion());
    }

    public static VacanteHerramienta toHerramientaDomain(VacanteHerramientaEntity entity) {
        return new VacanteHerramienta(entity.getId(), entity.getIdVacante(), entity.getDescripcion(), 
                                     entity.getStatus(), entity.getFechaCreacion());
    }

    public static VacanteFuncion toFuncionDomain(VacanteFuncionEntity entity) {
        return new VacanteFuncion(entity.getId(), entity.getIdVacante(), entity.getDescripcion(), 
                                  entity.getStatus(), entity.getFechaCreacion());
    }

    public static VacanteExperiencia toExperienciaDomain(VacanteExperienciaEntity entity) {
        return new VacanteExperiencia(entity.getId(), entity.getIdVacante(), entity.getTipo(), 
                                     entity.getDescripcion(), entity.getStatus(), entity.getFechaCreacion());
    }
}