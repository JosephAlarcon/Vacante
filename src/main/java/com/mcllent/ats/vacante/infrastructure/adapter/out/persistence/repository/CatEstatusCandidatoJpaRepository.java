package com.mcllent.ats.vacante.infrastructure.adapter.out.persistence.repository;

import com.mcllent.ats.vacante.infrastructure.adapter.out.persistence.entity.CatEstatusCandidatoEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface CatEstatusCandidatoJpaRepository extends JpaRepository<CatEstatusCandidatoEntity, Integer> {
    
	List<CatEstatusCandidatoEntity> findAllByStatusOrderByIdEstatusCandidato(Boolean status);
	Optional<CatEstatusCandidatoEntity> findByNombreAndStatus(String nombre, Boolean status);

}