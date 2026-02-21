package com.mcllent.ats.vacante.infrastructure.adapter.out.persistence.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mcllent.ats.vacante.infrastructure.adapter.out.persistence.entity.CatTipoVacanteEntity;


public interface CatTipoVacanteJpaRepository extends JpaRepository<CatTipoVacanteEntity,Long> {

}
