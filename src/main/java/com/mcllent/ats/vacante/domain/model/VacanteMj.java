package com.mcllent.ats.vacante.domain.model;
import java.time.LocalDate;
import java.time.LocalDateTime;

public record VacanteMj(
    Long id,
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
    Long idEmpresaContratante,    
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
	String tipoPosicionNombre,
    String tipoVacanteNombre,
    String estatusVacanteNombre,
    String usuarioResponsableNombre,
    Boolean status
) {

}

