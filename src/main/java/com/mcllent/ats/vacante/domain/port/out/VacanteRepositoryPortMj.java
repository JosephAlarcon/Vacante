package com.mcllent.ats.vacante.domain.port.out;

import java.util.Optional;
import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import com.mcllent.ats.vacante.domain.model.*;

public interface VacanteRepositoryPortMj {

    VacanteMj save(VacanteMj vacante);

    Optional<VacanteMj> findById(Long id);
    
    Optional<VacanteMj> findByVacanteName(String nombreVacante);
    
    List<VacanteMj> findAll();
    
    List<VacanteMj> findByClienteId(Long idCliente);
    
    Page<VacanteMj> findAllWithFilters(
            Long idCliente,
            Long idEstatusVacante,
            Long idTipoPosicion,
            Long idTipoVacante,
            Boolean statusPublicada,
            Long idUsuarioResponsable,
            String nombreCliente,
            Integer idEmpresaContratante,
            String searchTerm,
            Pageable pageable
    );

    List<VacanteTecnologia> findTecnologiasByVacante(Long vacanteId);
    
    List<VacanteHerramienta> findHerramientasByVacante(Long vacanteId);
    
    List<VacanteFuncion> findFuncionesByVacante(Long vacanteId);
    
    List<VacanteExperiencia> findExperienciasByVacante(Long vacanteId);
}