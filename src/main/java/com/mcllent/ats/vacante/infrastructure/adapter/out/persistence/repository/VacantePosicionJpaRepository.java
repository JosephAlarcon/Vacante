package com.mcllent.ats.vacante.infrastructure.adapter.out.persistence.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mcllent.ats.vacante.infrastructure.adapter.out.persistence.entity.VacantePosicionEntity;

public interface VacantePosicionJpaRepository extends JpaRepository<VacantePosicionEntity, Integer> {

	List<VacantePosicionEntity> findByIdVacanteAndStatus(Integer idVacante, Boolean status);
}
