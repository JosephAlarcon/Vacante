package com.mcllent.ats.vacante.infrastructure.adapter.out.persistence.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mcllent.ats.vacante.infrastructure.adapter.out.persistence.entity.VacanteEntity;


public interface VacanteJpaRepository extends JpaRepository<VacanteEntity,Long> {

}
