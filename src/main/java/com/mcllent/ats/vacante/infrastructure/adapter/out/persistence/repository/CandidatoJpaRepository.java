package com.mcllent.ats.vacante.infrastructure.adapter.out.persistence.repository;

import com.mcllent.ats.vacante.infrastructure.adapter.out.persistence.entity.CandidatoEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CandidatoJpaRepository extends JpaRepository<CandidatoEntity, Integer> {
}