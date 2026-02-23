package com.mcllent.ats.vacante.infrastructure.adapter.out.persistence.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.mcllent.ats.vacante.infrastructure.adapter.out.persistence.entity.VacanteExperienciaEntity;
import java.util.List;

public interface VacanteExperienciaJpaRepository extends JpaRepository<VacanteExperienciaEntity, Long> {
    List<VacanteExperienciaEntity> findByIdVacante(Long idVacante);
}