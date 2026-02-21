package com.mcllent.ats.vacante.infrastructure.adapter.in.web.dto;
 
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
 
@Data
@AllArgsConstructor
@NoArgsConstructor
public class UsuarioReclutadorDto {
    private Long idUsuario;
    private String nombre;
}