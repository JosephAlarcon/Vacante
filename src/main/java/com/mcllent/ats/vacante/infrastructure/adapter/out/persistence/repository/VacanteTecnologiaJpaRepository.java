package com.mcllent.ats.vacante.infrastructure.adapter.out.persistence.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.mcllent.ats.vacante.infrastructure.adapter.out.persistence.entity.VacanteTecnologiaEntity;
import java.util.List;

public interface VacanteTecnologiaJpaRepository extends JpaRepository<VacanteTecnologiaEntity, Long> {
    List<VacanteTecnologiaEntity> findByIdVacante(Long idVacante);
}