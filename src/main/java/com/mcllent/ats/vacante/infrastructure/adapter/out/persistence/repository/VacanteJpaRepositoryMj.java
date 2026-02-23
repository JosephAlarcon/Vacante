package com.mcllent.ats.vacante.infrastructure.adapter.out.persistence.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import com.mcllent.ats.vacante.infrastructure.adapter.out.persistence.entity.VacanteEntityMj;

@Repository
public interface VacanteJpaRepositoryMj extends JpaRepository<VacanteEntityMj, Long>,
                                               JpaSpecificationExecutor<VacanteEntityMj> {

    Optional<VacanteEntityMj> findByNombreVacante(String nombreVacante);
    List<VacanteEntityMj> findByClienteIdCliente(Long idCliente);

}