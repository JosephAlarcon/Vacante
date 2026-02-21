package com.mcllent.ats.vacante.infrastructure.adapter.in.web.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;

public record VacanteRequest(
		 Integer idVacante,
	     Integer idCliente,
	     Integer idTipoPosicion,
	     Integer idTipoVacante,
	     Integer idEstatusVacante,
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
	     Integer idUsuarioCreo,
	     Integer idUsuarioResponsable,
	     Boolean statusPublicada,
	     String descRequerimiento,
	     LocalDateTime fechaCreacion,
	     LocalDateTime fechaActualizacion,
	     String ticket,
	     String nombreCliente,
	     Integer idEmpresaContratante,
	     Boolean publicarCampo,
	     Integer tipoRequerimiento,
	     String descRequerimientoPublicar,
	     String tecnologias,
	     String herramientas,
	     String certificaciones,
	     String funciones,
	     String tarifa,
	     String esquemaCotizacion,
	     String perfilSolicitado,
	     Boolean status,
	     VacanteSeleccionRequest seleccion,
	     RequestSiglas siglas
		) {

}
