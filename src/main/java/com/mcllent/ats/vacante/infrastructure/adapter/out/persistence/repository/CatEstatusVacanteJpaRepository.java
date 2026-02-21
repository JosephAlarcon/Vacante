package com.mcllent.ats.vacante.infrastructure.adapter.out.persistence.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mcllent.ats.vacante.infrastructure.adapter.out.persistence.entity.CatEstatusVacanteEntity;


public interface CatEstatusVacanteJpaRepository extends JpaRepository<CatEstatusVacanteEntity,Integer> {

}
