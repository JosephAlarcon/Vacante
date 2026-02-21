package com.mcllent.ats.vacante.infrastructure.adapter.in.web.dto;
 
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;
 
@Data
@AllArgsConstructor
@NoArgsConstructor
public class AsignacionResponseDto {
    private Integer idRelUsuarioVacante;
    private UsuarioReclutadorDto usuario;
    private Boolean status;
    private LocalDateTime fechaAsignacion;
}