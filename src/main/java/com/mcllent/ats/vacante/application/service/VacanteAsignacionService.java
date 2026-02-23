package com.mcllent.ats.vacante.application.service;
 
import com.mcllent.ats.vacante.infrastructure.adapter.out.persistence.entity.RelUsuarioVacanteEntity;
import com.mcllent.ats.vacante.infrastructure.adapter.out.persistence.entity.UsuarioEntity;
import com.mcllent.ats.vacante.infrastructure.adapter.out.persistence.entity.VacanteEntity;
import com.mcllent.ats.vacante.infrastructure.adapter.out.persistence.repository.RelUsuarioVacanteJpaRepository;
import com.mcllent.ats.vacante.infrastructure.adapter.out.persistence.repository.UsuarioJpaRepository;
import com.mcllent.ats.vacante.infrastructure.adapter.out.persistence.repository.VacanteJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
 
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
 
@Service
@RequiredArgsConstructor
public class VacanteAsignacionService {
 
    private final RelUsuarioVacanteJpaRepository relRepository;
    private final UsuarioJpaRepository usuarioRepository;
    private final VacanteJpaRepository vacanteRepository;
 
    
    public List<UsuarioEntity> listarUsuariosActivos() {
        return usuarioRepository.findByStatus(true);
    }
 
    public List<RelUsuarioVacanteEntity> listarAsignados(Long idVacante) {
        return relRepository.findByVacante_IdVacanteAndStatusTrue(idVacante);
    }
 
   
    @Transactional
    public void asignarReclutador(Long idVacante, Long idUsuario) {
        long actuales = relRepository.countByVacante_IdVacanteAndStatusTrue(idVacante);
        if (actuales >= 10) {
            throw new RuntimeException("La vacante ya tiene el máximo de 10 reclutadores asignados.");
        }
 
        Optional<RelUsuarioVacanteEntity> existente = relRepository.findByVacante_IdVacanteAndUsuario_IdUsuario(idVacante, idUsuario);
 
        if (existente.isPresent()) {
            RelUsuarioVacanteEntity rel = existente.get();
            if (!rel.getStatus()) {
                rel.setStatus(true);
                rel.setFechaAsignacion(LocalDateTime.now());
                relRepository.save(rel);
            }
        } else {
            VacanteEntity vacante = vacanteRepository.findById(idVacante)
                    .orElseThrow(() -> new RuntimeException("Vacante no encontrada"));
            UsuarioEntity usuario = usuarioRepository.findById(idUsuario)
                    .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
 
            RelUsuarioVacanteEntity nuevaRel = new RelUsuarioVacanteEntity();
            nuevaRel.setVacante(vacante);
            nuevaRel.setUsuario(usuario);
            nuevaRel.setStatus(true);
            nuevaRel.setFechaAsignacion(LocalDateTime.now());
            relRepository.save(nuevaRel);
        }
    }
 
    
    @Transactional
    public void desasignarReclutador(Long idVacante, Long idUsuario) {
        long actuales = relRepository.countByVacante_IdVacanteAndStatusTrue(idVacante);
        if (actuales <= 1) {
             Optional<RelUsuarioVacanteEntity> aBorrar = relRepository.findByVacante_IdVacanteAndUsuario_IdUsuario(idVacante, idUsuario);
             if (aBorrar.isPresent() && aBorrar.get().getStatus()) {
                 throw new RuntimeException("No puedes eliminar al último reclutador. La vacante debe tener al menos uno.");
             }
        }
 
        RelUsuarioVacanteEntity rel = relRepository.findByVacante_IdVacanteAndUsuario_IdUsuario(idVacante, idUsuario)
                .orElseThrow(() -> new RuntimeException("El usuario no está asignado a esta vacante"));
 
        rel.setStatus(false);
        relRepository.save(rel);
    }
}