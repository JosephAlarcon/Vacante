package com.mcllent.ats.vacante.infrastructure.adapter.out.persistence.repository;

import com.mcllent.ats.vacante.infrastructure.adapter.out.persistence.entity.PosicionCandidatoEntity;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

public interface PosicionCandidatoJpaRepository extends JpaRepository<PosicionCandidatoEntity, Integer> {

	long countByIdPosicionIn(List<Integer> idsPosicion);
}