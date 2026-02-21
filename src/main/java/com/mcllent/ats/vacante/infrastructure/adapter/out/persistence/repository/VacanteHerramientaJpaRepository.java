package com.mcllent.ats.vacante.infrastructure.adapter.out.persistence.repository;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mcllent.ats.vacante.infrastructure.adapter.out.persistence.entity.VacanteHerramientaEntity;

public interface VacanteHerramientaJpaRepository extends JpaRepository<VacanteHerramientaEntity, Long> {
    List<VacanteHerramientaEntity> findByIdVacante(Long idVacante);
}