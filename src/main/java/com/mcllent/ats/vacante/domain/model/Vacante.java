package com.mcllent.ats.vacante.domain.model;

import java.time.LocalDate;
import java.time.LocalDateTime;

public record Vacante(
    Long idVacante,
    Long idCliente,
    Long idTipoPosicion,
    Long idTipoVacante,
    Long idEstatusVacante,
    String nombreVacante,
    String formacion,
    String formacionComplementaria,
    String edadSugerida,
    String genero,
    String tiempoExperiencia,
    String horarioTrabajo,
    String modalidadTrabajo,
    String lugarTrabajo,
    String duracionContrato,
    LocalDate fechaLimite,
    Boolean reingreso,
    String nombreArea,
    String nombreProyecto,
    Integer numeroPosiciones,
    String comentariosAdicionales,
    Long idUsuario,
    Long idUsuarioResponsable,
    Boolean statusPublicada,
    String descRequerimiento,
    LocalDateTime fechaCreacion,
    LocalDateTime fechaActualizacion,
    String ticket,
    String nombreCliente,
    Integer idEmpresaContratante,
    Boolean publicarCampo,
    String tipoRequerimiento,
    String descRequerimientoPublicar,
    String tecnologias,
    String herramientas,
    String certificaciones,
    String funciones,
    String tarifa,
    String esquemaContratacion,
    String perfilSolicitado,
    VacanteSeleccion seleccion,
    Boolean status,
    
    String tipoPosicionNombre,
    String tipoVacanteNombre,
    String estatusVacanteNombre,
    String usuarioResponsableNombre
) {
    public boolean estaActiva() {
        if (!Boolean.TRUE.equals(statusPublicada)) return false;
        return fechaLimite == null || !fechaLimite.isBefore(LocalDate.now());
    }

    public boolean haExpirado() {
        return fechaLimite != null && fechaLimite.isBefore(LocalDate.now());
    }

    public boolean esVacanteMultiple() {
        return numeroPosiciones != null && numeroPosiciones > 1;
    }

    public boolean aceptaReingresos() {
        return Boolean.TRUE.equals(reingreso);
    }

    public String getEstado() {
        return this.estatusVacanteNombre;
    }

   public Vacante actualizarInformacion(Vacante n) {
    return new Vacante(
        this.idVacante, 
        n.idCliente() != null ? n.idCliente() : this.idCliente,
        n.idTipoPosicion() != null ? n.idTipoPosicion() : this.idTipoPosicion,
        n.idTipoVacante() != null ? n.idTipoVacante() : this.idTipoVacante,
        n.idEstatusVacante() != null ? n.idEstatusVacante() : this.idEstatusVacante,
        n.nombreVacante() != null ? n.nombreVacante() : this.nombreVacante,
        n.formacion() != null ? n.formacion() : this.formacion,
        n.formacionComplementaria() != null ? n.formacionComplementaria() : this.formacionComplementaria,
        n.edadSugerida() != null ? n.edadSugerida() : this.edadSugerida,
        n.genero() != null ? n.genero() : this.genero,
        n.tiempoExperiencia() != null ? n.tiempoExperiencia() : this.tiempoExperiencia,
        n.horarioTrabajo() != null ? n.horarioTrabajo() : this.horarioTrabajo,
        n.modalidadTrabajo() != null ? n.modalidadTrabajo() : this.modalidadTrabajo,
        n.lugarTrabajo() != null ? n.lugarTrabajo() : this.lugarTrabajo,
        n.duracionContrato() != null ? n.duracionContrato() : this.duracionContrato,
        n.fechaLimite() != null ? n.fechaLimite() : this.fechaLimite,
        n.reingreso() != null ? n.reingreso() : this.reingreso,
        n.nombreArea() != null ? n.nombreArea() : this.nombreArea,
        n.nombreProyecto() != null ? n.nombreProyecto() : this.nombreProyecto,
        n.numeroPosiciones() != null ? n.numeroPosiciones() : this.numeroPosiciones,
        n.comentariosAdicionales() != null ? n.comentariosAdicionales() : this.comentariosAdicionales,
        n.idUsuario() != null ? n.idUsuario() : this.idUsuario,
        n.idUsuarioResponsable() != null ? n.idUsuarioResponsable() : this.idUsuarioResponsable,
        n.statusPublicada() != null ? n.statusPublicada() : this.statusPublicada,
        n.descRequerimiento() != null ? n.descRequerimiento() : this.descRequerimiento,
        this.fechaCreacion, 	
        LocalDateTime.now(), 
        n.ticket() != null ? n.ticket() : this.ticket, 
        n.nombreCliente() != null ? n.nombreCliente() : this.nombreCliente,
        n.idEmpresaContratante() != null ? n.idEmpresaContratante() : this.idEmpresaContratante,
        n.publicarCampo() != null ? n.publicarCampo() : this.publicarCampo,
        n.tipoRequerimiento() != null ? n.tipoRequerimiento() : this.tipoRequerimiento,
        n.descRequerimientoPublicar() != null ? n.descRequerimientoPublicar() : this.descRequerimientoPublicar,
        n.tecnologias() != null ? n.tecnologias() : this.tecnologias,
        n.herramientas() != null ? n.herramientas() : this.herramientas,
        n.certificaciones() != null ? n.certificaciones() : this.certificaciones,
        n.funciones() != null ? n.funciones() : this.funciones,
        n.tarifa() != null ? n.tarifa() : this.tarifa,
        n.esquemaContratacion() != null ? n.esquemaContratacion() : this.esquemaContratacion,
        n.perfilSolicitado() != null ? n.perfilSolicitado() : this.perfilSolicitado,
        n.seleccion() != null ? n.seleccion() : this.seleccion,
        n.status() != null ? n.status() : this.status, 
        n.tipoPosicionNombre() != null ? n.tipoPosicionNombre() : this.tipoPosicionNombre,
        n.tipoVacanteNombre() != null ? n.tipoVacanteNombre() : this.tipoVacanteNombre,
        n.estatusVacanteNombre() != null ? n.estatusVacanteNombre() : this.estatusVacanteNombre,
        n.usuarioResponsableNombre() != null ? n.usuarioResponsableNombre() : this.usuarioResponsableNombre
    );
}
}