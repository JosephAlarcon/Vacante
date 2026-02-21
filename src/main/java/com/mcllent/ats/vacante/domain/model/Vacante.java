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
        if (!Boolean.TRUE.equals(statusPublicada)) {
            return false;
        }
        if (fechaLimite == null) {
            return true;
        }
        return !fechaLimite.isBefore(LocalDate.now());
    }

    public boolean haExpirado() {
        if (fechaLimite == null) {
            return false;
        }
        return fechaLimite.isBefore(LocalDate.now());
    }

    public boolean esVacanteMultiple() {
        return numeroPosiciones != null && numeroPosiciones > 1;
    }

    public boolean aceptaReingresos() {
        return Boolean.TRUE.equals(reingreso);
    }
}