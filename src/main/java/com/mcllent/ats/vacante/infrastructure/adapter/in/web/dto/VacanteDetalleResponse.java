package com.mcllent.ats.vacante.infrastructure.adapter.in.web.dto;
import java.util.List;

public record VacanteDetalleResponse(
        Long id,
        String nombreCliente,
        String nombreVacante,
        String nombreArea,
        String perfilSolicitado,      
        String nivelExperiencia,     
        String empresaContratante, 
        Integer numeroPosiciones,
        
        List<TecnologiaDto> tecnologias, 
        List<HerramientaDto> herramientas,
        List<FuncionDto> funciones,
        List<ExperienciaDto> certificaciones,
        
        String estado,              
        Long tipoPosicionId,       
        String tipoPosicionNombre,
        String horarioTrabajo,
        String lugarTrabajo,
        String modalidadTrabajo,
        String duracionContrato,
        
        String edadSugerida,        
        String genero,
        String comentariosAdicionales,
        
        String tarifa,
        String esquemaContratacion,
        String tipoRequerimiento,
        String descRequerimientoPublicar,
        Boolean publicarCampo,
        String ticket
) {}
