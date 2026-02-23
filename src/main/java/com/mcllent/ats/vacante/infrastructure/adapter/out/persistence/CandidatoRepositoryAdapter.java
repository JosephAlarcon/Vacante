package com.mcllent.ats.vacante.infrastructure.adapter.out.persistence;

import com.mcllent.ats.vacante.domain.model.Candidato;
import com.mcllent.ats.vacante.domain.model.EstatusCandidato;
import com.mcllent.ats.vacante.domain.model.VacanteEstatusCandidato;
import com.mcllent.ats.vacante.domain.port.out.CandidatoRepositoryPort;
import com.mcllent.ats.vacante.infrastructure.adapter.out.persistence.entity.CandidatoEntity;
import com.mcllent.ats.vacante.infrastructure.adapter.out.persistence.entity.PosicionCandidatoEntity;
import com.mcllent.ats.vacante.infrastructure.adapter.out.persistence.entity.VacanteEstatusCandidatoEntity;
import com.mcllent.ats.vacante.infrastructure.adapter.out.persistence.mapper.CandidatoMapper;
import com.mcllent.ats.vacante.infrastructure.adapter.out.persistence.repository.CandidatoJpaRepository;
import com.mcllent.ats.vacante.infrastructure.adapter.out.persistence.repository.CatEstatusCandidatoJpaRepository;
import com.mcllent.ats.vacante.infrastructure.adapter.out.persistence.repository.PosicionCandidatoJpaRepository;
import com.mcllent.ats.vacante.infrastructure.adapter.out.persistence.repository.VacanteEstatusCandidatoJpaRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Repository;

import jakarta.persistence.EntityNotFoundException;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Slf4j
@Repository
@RequiredArgsConstructor
public class CandidatoRepositoryAdapter implements CandidatoRepositoryPort {

    private final CandidatoJpaRepository candidatoRepo;
    private final CatEstatusCandidatoJpaRepository estatusRepo;
    private final VacanteEstatusCandidatoJpaRepository vacanteEstatusCandidatoRepo;
    private final PosicionCandidatoJpaRepository posicionCandidatoRepo;

    @Override
    public VacanteEstatusCandidato asignarCandidatoAVacante(Integer idCandidato, Integer idVacante) {
        log.info("🎯 Asignando candidato {} a vacante {}", idCandidato, idVacante);
        
        try {
            // Verificar que el candidato existe
            if (!candidatoRepo.existsById(idCandidato)) {
                throw new EntityNotFoundException("Candidato con ID " + idCandidato + " no encontrado");
            }

            // Verificar si ya está asignado a esta vacante
            Optional<VacanteEstatusCandidatoEntity> existente = vacanteEstatusCandidatoRepo
                .findByIdCandidatoAndIdVacanteAndStatus(idCandidato, idVacante, true);
            
            if (existente.isPresent()) {
                throw new RuntimeException("El candidato ya está asignado a esta vacante");
            }

            // Crear nueva asignación con estatus "Asignado" (ID = 5)
            VacanteEstatusCandidatoEntity entity = new VacanteEstatusCandidatoEntity();
            entity.setIdCandidato(idCandidato);
            entity.setIdVacante(idVacante);
            entity.setIdEstatusCandidato(5); // "Asignado"
            entity.setFechaUltimoEstatus(LocalDateTime.now());
            entity.setStatus(true);
            entity.setFechaCreacion(LocalDateTime.now());
            entity.setFechaActualizacion(LocalDateTime.now());

            VacanteEstatusCandidatoEntity saved = vacanteEstatusCandidatoRepo.save(entity);
            CandidatoEntity candidato = candidatoRepo.findById(entity.getIdCandidato()).orElse(null);
            String email    = candidato != null ? candidato.getEmail()    : null;
            String telefono = candidato != null ? candidato.getTelefono() : null;
            String cvUrl    = candidato != null ? candidato.getCvUrl()    : null;
            return CandidatoMapper.toDomain(saved, email, telefono, cvUrl);
            
        } catch (Exception e) {
            log.error("❌ Error al asignar candidato {} a vacante {}: {}", idCandidato, idVacante, e.getMessage());
            throw e;
        }
    }

    @Override
    public VacanteEstatusCandidato cambiarEstadoCandidato(Integer idVacanteCandidato, Integer idNuevoEstatus, String motivo) {
        log.info("🔄 Cambiando estado de vacante-candidato {} a estatus {}", idVacanteCandidato, idNuevoEstatus);
        
        try {
            VacanteEstatusCandidatoEntity entity = vacanteEstatusCandidatoRepo
                .findById(idVacanteCandidato)
                .orElseThrow(() -> new EntityNotFoundException("Asignación candidato-vacante con ID " + idVacanteCandidato + " no encontrada"));

            // Verificar que el estatus existe
            if (!estatusRepo.existsById(idNuevoEstatus)) {
                throw new EntityNotFoundException("Estatus con ID " + idNuevoEstatus + " no encontrado");
            }

            // Actualizar el estatus
            entity.setIdEstatusCandidato(idNuevoEstatus);
            entity.setFechaUltimoEstatus(LocalDateTime.now());
            entity.setFechaActualizacion(LocalDateTime.now());
            
            VacanteEstatusCandidatoEntity saved = vacanteEstatusCandidatoRepo.save(entity);

            CandidatoEntity candidato = candidatoRepo.findById(entity.getIdCandidato()).orElse(null);
            String email    = candidato != null ? candidato.getEmail()    : null;
            String telefono = candidato != null ? candidato.getTelefono() : null;
            String cvUrl    = candidato != null ? candidato.getCvUrl()    : null;

            return CandidatoMapper.toDomain(saved, email, telefono, cvUrl);
            
        } catch (Exception e) {
            log.error("❌ Error al cambiar estado: {}", e.getMessage());
            throw e;
        }
    }

    @Override
    public void eliminarCandidatoDeProceso(Integer idVacanteCandidato, String motivo) {
        log.info("🗑️ Eliminando candidato del proceso. ID: {}, Motivo: {}", idVacanteCandidato, motivo);
        
        try {
            VacanteEstatusCandidatoEntity entity = vacanteEstatusCandidatoRepo
                .findById(idVacanteCandidato)
                .orElseThrow(() -> new EntityNotFoundException("Asignación candidato-vacante con ID " + idVacanteCandidato + " no encontrada"));

            // Soft delete - cambiar status a false
            entity.setStatus(false);
            entity.setFechaActualizacion(LocalDateTime.now());
            
            vacanteEstatusCandidatoRepo.save(entity);
            log.info("✅ Candidato eliminado del proceso exitosamente");
            
        } catch (Exception e) {
            log.error("❌ Error al eliminar candidato del proceso: {}", e.getMessage());
            throw e;
        }
    }

    @Override
    public void asignarCandidatoAPosicion(Integer idCandidato, Integer idPosicion) {
        log.info("🎯 Asignando candidato {} a posición {}", idCandidato, idPosicion);
        
        try {
            // Verificar que el candidato existe
            if (!candidatoRepo.existsById(idCandidato)) {
                throw new EntityNotFoundException("Candidato con ID " + idCandidato + " no encontrado");
            }

            // Crear nueva asignación a posición
            PosicionCandidatoEntity entity = new PosicionCandidatoEntity();
            entity.setIdCandidato(idCandidato);
            entity.setIdPosicion(idPosicion);
            entity.setComentarios("Asignado automáticamente");
            entity.setStatus(true);
            entity.setFechaCreacion(LocalDateTime.now());
            entity.setFechaActualizacion(LocalDateTime.now());

            posicionCandidatoRepo.save(entity);
            log.info("✅ Candidato asignado a posición exitosamente");
            
        } catch (Exception e) {
            log.error("❌ Error al asignar candidato a posición: {}", e.getMessage());
            throw e;
        }
    }

    @Override
    public Optional<Candidato> findCandidatoById(Integer id) {
        log.debug("🔍 Buscando candidato con ID: {}", id);
        return candidatoRepo.findById(id)
            .map(CandidatoMapper::toDomain);
    }
    
    @Override
    public List<Candidato> buscarDisponiblesParaVacante(String term, Integer idVacante) {
        List<Integer> yaAsignados = vacanteEstatusCandidatoRepo
            .findByIdVacanteAndStatus(idVacante, true)
            .stream()
            .map(VacanteEstatusCandidatoEntity::getIdCandidato)
            .collect(Collectors.toList());

        return candidatoRepo.findAll()
            .stream()
            .filter(c -> Boolean.TRUE.equals(c.getStatus()))
            .filter(c -> !yaAsignados.contains(c.getIdCandidato()))
            .filter(c -> {
                String nombre = (c.getNombre() + " " +
                    (c.getApellidoPaterno() != null ? c.getApellidoPaterno() : "") + " " +
                    (c.getApellidoMaterno() != null ? c.getApellidoMaterno() : "")).toLowerCase();
                return nombre.contains(term.toLowerCase());
            })
            .map(CandidatoMapper::toDomain)
            .collect(Collectors.toList());
    }

    @Override
    public Optional<EstatusCandidato> findEstatusById(Integer id) {
        log.debug("🔍 Buscando estatus con ID: {}", id);
        return estatusRepo.findById(id)
            .map(CandidatoMapper::toDomain);
    }

    @Override
    public Optional<EstatusCandidato> findEstatusByNombre(String nombre) {
        log.debug("🔍 Buscando estatus por nombre: {}", nombre);
        return estatusRepo.findByNombreAndStatus(nombre, true)
            .map(CandidatoMapper::toDomain);
    }

    @Override
    public List<EstatusCandidato> findAllEstatus() {
        log.info("🎉 EJECUTANDO findAllEstatus() - Obteniendo catálogo de estatus");
        return estatusRepo.findAllByStatusOrderByIdEstatusCandidato(true)
            .stream()
            .map(CandidatoMapper::toDomain)
            .collect(Collectors.toList());
    }

    @Override
    public List<VacanteEstatusCandidato> findByVacanteActivos(Integer idVacante) {
        return vacanteEstatusCandidatoRepo.findByIdVacanteAndStatus(idVacante, true)
            .stream()
            .map(entity -> {
            	CandidatoEntity candidato = candidatoRepo.findById(entity.getIdCandidato()).orElse(null);
                String email    = candidato != null ? candidato.getEmail()  : null;
                String telefono = candidato != null ? candidato.getTelefono() : null;
                String cvUrl    = candidato != null ? candidato.getCvUrl()   : null;
                return CandidatoMapper.toDomain(entity, email, telefono, cvUrl);
            })
            .collect(Collectors.toList());
    }

    @Override
    public long countPosicionesOcupadas(Integer idVacante) {
        log.debug("🔍 Contando posiciones ocupadas para vacante: {}", idVacante);
        return vacanteEstatusCandidatoRepo.countByIdVacanteAndStatus(idVacante, true);
    }
}