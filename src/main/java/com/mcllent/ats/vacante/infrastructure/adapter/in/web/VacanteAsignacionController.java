package com.mcllent.ats.vacante.infrastructure.adapter.in.web;
 
import com.mcllent.ats.vacante.application.service.VacanteAsignacionService;
import com.mcllent.ats.vacante.infrastructure.adapter.in.web.dto.ApiResponseDto;
import com.mcllent.ats.vacante.infrastructure.adapter.in.web.dto.AsignacionResponseDto;
import com.mcllent.ats.vacante.infrastructure.adapter.in.web.dto.UsuarioReclutadorDto;
import com.mcllent.ats.vacante.infrastructure.adapter.out.persistence.entity.RelUsuarioVacanteEntity;
import com.mcllent.ats.vacante.infrastructure.adapter.out.persistence.entity.UsuarioEntity;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
 
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
 
@RestController
@RequestMapping("/api/vacante/asignacion")
@RequiredArgsConstructor
public class VacanteAsignacionController {
 
    private final VacanteAsignacionService asignacionService;
 
    
    @GetMapping("/usuarios-disponibles")
    public ResponseEntity<List<UsuarioReclutadorDto>> listarUsuarios() {
        List<UsuarioEntity> usuarios = asignacionService.listarUsuariosActivos();

        List<UsuarioReclutadorDto> dtos = usuarios.stream()
            .map(u -> new UsuarioReclutadorDto(u.getIdUsuario(), u.getNombre()))
            .collect(Collectors.toList());
 
        return ResponseEntity.ok(dtos);
    }

    @GetMapping("/asignados/{idVacante}")
    public ResponseEntity<List<AsignacionResponseDto>> verAsignados(@PathVariable Long idVacante) {
        List<RelUsuarioVacanteEntity> asignados = asignacionService.listarAsignados(idVacante);
 
        
        List<AsignacionResponseDto> dtos = asignados.stream()
            .map(rel -> new AsignacionResponseDto(
                rel.getIdRelUsuarioVacante(),
                new UsuarioReclutadorDto(rel.getUsuario().getIdUsuario(), rel.getUsuario().getNombre()),
                rel.getStatus(),
                rel.getFechaAsignacion()
            ))
            .collect(Collectors.toList());
 
        return ResponseEntity.ok(dtos);
    }
 
    
    @PostMapping("/asignar")
    public ResponseEntity<ApiResponseDto> asignarReclutador(@RequestBody Map<String, Object> payload) {
        try {
            Long idVacante = Long.valueOf(payload.get("idVacante").toString());
            Long idUsuario = Long.valueOf(payload.get("idUsuario").toString());
 
            asignacionService.asignarReclutador(idVacante, idUsuario);
            return ResponseEntity.ok(new ApiResponseDto<>(true, "Reclutador asignado correctamente", null));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(new ApiResponseDto<>(false, e.getMessage(), null));
        }
    }
 
   
    @PostMapping("/desasignar")
    public ResponseEntity<ApiResponseDto> desasignarReclutador(@RequestBody Map<String, Object> payload) {
        try {
            Long idVacante = Long.valueOf(payload.get("idVacante").toString());
            Long idUsuario = Long.valueOf(payload.get("idUsuario").toString());
 
            asignacionService.desasignarReclutador(idVacante, idUsuario);
            return ResponseEntity.ok(new ApiResponseDto<>(true, "Reclutador desasignado correctamente", null));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(new ApiResponseDto<>(false, e.getMessage(), null));
        }
    }
}