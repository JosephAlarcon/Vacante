package com.mcllent.ats.vacante.infrastructure.adapter.out.persistence.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.mcllent.ats.vacante.infrastructure.adapter.out.persistence.entity.VacanteFuncionEntity;
import java.util.List;

public interface VacanteFuncionJpaRepository extends JpaRepository<VacanteFuncionEntity, Long>{
    List<VacanteFuncionEntity> findByIdVacante(Long idVacante);
}
