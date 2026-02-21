package com.mcllent.ats.vacante.infrastructure.adapter.out.persistence;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Repository;

import com.mcllent.ats.vacante.domain.model.VacanteExperiencia;
import com.mcllent.ats.vacante.domain.model.VacanteFuncion;
import com.mcllent.ats.vacante.domain.model.VacanteHerramienta;
import com.mcllent.ats.vacante.domain.model.VacanteMj;
import com.mcllent.ats.vacante.domain.model.VacanteTecnologia;
import com.mcllent.ats.vacante.domain.port.out.VacanteRepositoryPortMj;
import com.mcllent.ats.vacante.infrastructure.adapter.out.persistence.entity.VacanteEntityMj;
import com.mcllent.ats.vacante.infrastructure.adapter.out.persistence.mapper.VacantePersistenceMapper;
import com.mcllent.ats.vacante.infrastructure.adapter.out.persistence.repository.VacanteExperienciaJpaRepository;
import com.mcllent.ats.vacante.infrastructure.adapter.out.persistence.repository.VacanteFuncionJpaRepository;
import com.mcllent.ats.vacante.infrastructure.adapter.out.persistence.repository.VacanteHerramientaJpaRepository;
import com.mcllent.ats.vacante.infrastructure.adapter.out.persistence.repository.VacanteJpaRepositoryMj;
import com.mcllent.ats.vacante.infrastructure.adapter.out.persistence.repository.VacanteTecnologiaJpaRepository;
import com.mcllent.ats.vacante.infrastructure.adapter.out.persistence.repository.specification.VacanteSpecification;

import lombok.RequiredArgsConstructor;

@Repository
@RequiredArgsConstructor
public class VacanteRepositoryAdapter implements VacanteRepositoryPortMj {

    private final VacanteJpaRepositoryMj vacanteRepo;
    private final VacanteTecnologiaJpaRepository tecnologiaRepo;
    private final VacanteHerramientaJpaRepository herramientaRepo;
    private final VacanteFuncionJpaRepository funcionRepo;
    private final VacanteExperienciaJpaRepository experienciaRepo;

    @Override
    public Optional<VacanteMj> findById(Long id) {
        return vacanteRepo.findById(id)
                .map(VacantePersistenceMapper::toVacanteDomain);
    }

    @Override
    public Optional<VacanteMj> findByVacanteName(String nombreVacante) {
        return vacanteRepo.findByNombreVacante(nombreVacante)
                .map(VacantePersistenceMapper::toVacanteDomain);
    }

    @Override
    public List<VacanteMj> findAll() {
        return vacanteRepo.findAll().stream()
                .map(VacantePersistenceMapper::toVacanteDomain)
                .collect(Collectors.toList());
    }

    @Override
    public List<VacanteMj> findByClienteId(Long idCliente) {
        return vacanteRepo.findByClienteIdCliente(idCliente).stream()
                .map(VacantePersistenceMapper::toVacanteDomain)
                .collect(Collectors.toList());
    }

    @Override
    public VacanteMj save(VacanteMj vacante) {
        VacanteEntityMj entity = VacantePersistenceMapper.toEntity(vacante);
        VacanteEntityMj savedEntity = vacanteRepo.save(entity);
        return VacantePersistenceMapper.toVacanteDomain(savedEntity);
    }

    @Override
    public Page<VacanteMj> findAllWithFilters(
            Long idCliente, Long idEstatusVacante, Long idTipoPosicion,
            Long idTipoVacante, Boolean statusPublicada, Long idUsuarioResponsable,
            String nombreCliente, Integer idEmpresaContratante, String searchTerm,
            Pageable pageable) {

        Specification<VacanteEntityMj> spec = VacanteSpecification.withFilters(
                idCliente, idEstatusVacante, idTipoPosicion, idTipoVacante,
                statusPublicada, idUsuarioResponsable, nombreCliente,
                idEmpresaContratante, searchTerm
        );

        return vacanteRepo.findAll(spec, pageable)
                .map(VacantePersistenceMapper::toVacanteDomain);
    }


    @Override
    public List<VacanteTecnologia> findTecnologiasByVacante(Long vacanteId) {
        return tecnologiaRepo.findByIdVacante(vacanteId).stream()
                .map(VacantePersistenceMapper::toTecnologiaDomain)
                .collect(Collectors.toList());
    }

    @Override
    public List<VacanteHerramienta> findHerramientasByVacante(Long vacanteId) {
        return herramientaRepo.findByIdVacante(vacanteId).stream()
                .map(VacantePersistenceMapper::toHerramientaDomain)
                .collect(Collectors.toList());
    }

    @Override
    public List<VacanteFuncion> findFuncionesByVacante(Long vacanteId) {
        return funcionRepo.findByIdVacante(vacanteId).stream()
                .map(VacantePersistenceMapper::toFuncionDomain)
                .collect(Collectors.toList());
    }

    @Override
    public List<VacanteExperiencia> findExperienciasByVacante(Long vacanteId) {
        return experienciaRepo.findByIdVacante(vacanteId).stream()
                .map(VacantePersistenceMapper::toExperienciaDomain)
                .collect(Collectors.toList());
    }
}