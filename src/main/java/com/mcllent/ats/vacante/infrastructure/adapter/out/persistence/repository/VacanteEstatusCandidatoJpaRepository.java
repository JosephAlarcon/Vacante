package com.mcllent.ats.vacante.infrastructure.adapter.out.persistence.repository;

import com.mcllent.ats.vacante.infrastructure.adapter.out.persistence.entity.VacanteEstatusCandidatoEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface VacanteEstatusCandidatoJpaRepository extends JpaRepository<VacanteEstatusCandidatoEntity, Integer> {
    
	Optional<VacanteEstatusCandidatoEntity> findByIdCandidatoAndIdVacanteAndStatus(Integer idCandidato, Integer idVacante, Boolean status);
	List<VacanteEstatusCandidatoEntity> findByIdVacanteAndStatus(Integer idVacante, Boolean status);
	long countByIdVacanteAndStatus(Integer idVacante, Boolean status);
}