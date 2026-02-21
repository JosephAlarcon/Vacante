package com.mcllent.ats.vacante.infrastructure.adapter.out.persistence.repository;
 
import com.mcllent.ats.vacante.infrastructure.adapter.out.persistence.entity.RelUsuarioVacanteEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
 
import java.util.List;
import java.util.Optional;
 
@Repository
public interface RelUsuarioVacanteJpaRepository extends JpaRepository<RelUsuarioVacanteEntity, Integer> {

    List<RelUsuarioVacanteEntity> findByVacante_IdVacanteAndStatusTrue(Long idVacante);

    Optional<RelUsuarioVacanteEntity> findByVacante_IdVacanteAndUsuario_IdUsuario(Long idVacante, Long idUsuario);
 
 
    long countByVacante_IdVacanteAndStatusTrue(Long idVacante);
}