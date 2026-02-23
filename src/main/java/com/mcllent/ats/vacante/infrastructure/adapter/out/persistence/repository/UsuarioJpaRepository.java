package com.mcllent.ats.vacante.infrastructure.adapter.out.persistence.repository;

import java.util.List;


import org.springframework.data.jpa.repository.JpaRepository;

import com.mcllent.ats.vacante.infrastructure.adapter.out.persistence.entity.UsuarioEntity;


public interface UsuarioJpaRepository extends JpaRepository<UsuarioEntity,Long> {

	List<UsuarioEntity> findByStatus(Boolean status);


}
