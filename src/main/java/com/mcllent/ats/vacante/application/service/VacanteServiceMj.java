package com.mcllent.ats.vacante.application.service;
import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.mcllent.ats.vacante.domain.model.VacanteExperiencia;
import com.mcllent.ats.vacante.domain.model.VacanteFuncion;
import com.mcllent.ats.vacante.domain.model.VacanteHerramienta;
import com.mcllent.ats.vacante.domain.model.VacanteMj;
import com.mcllent.ats.vacante.domain.model.VacanteTecnologia;
import com.mcllent.ats.vacante.domain.port.out.VacanteRepositoryPortMj;
import com.mcllent.ats.vacante.infrastructure.adapter.in.web.dto.VacanteConsultaResponse;
import com.mcllent.ats.vacante.infrastructure.adapter.in.web.exception.VacanteNotFoundException;
import com.mcllent.ats.vacante.infrastructure.adapter.out.persistence.mapper.VacanteWebMapper;

public class VacanteServiceMj {

    private final VacanteRepositoryPortMj vacantePort;

    public VacanteServiceMj(VacanteRepositoryPortMj vacantePort) {
        this.vacantePort = vacantePort;
    }

    public VacanteMj obtenerPorId(Long id) {
        return vacantePort.findById(id)
                .orElseThrow(() -> new VacanteNotFoundException("Vacante no encontrada con id: " + id));
    }

    public VacanteMj obtenerPorNombre(String nombreVacante) {
        return vacantePort.findByVacanteName(nombreVacante)
                .orElseThrow(() -> new VacanteNotFoundException("Vacante no encontrada con nombre: " + nombreVacante));
    }

    public List<VacanteMj> listarTodas() {
        return vacantePort.findAll();
    }

    public List<VacanteMj> listarPorCliente(Long idCliente) {
        return vacantePort.findByClienteId(idCliente);
    }

    public Page<VacanteMj> listarVacantesConFiltros(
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
    ) {
        return vacantePort.findAllWithFilters(
                idCliente,
                idEstatusVacante,
                idTipoPosicion,
                idTipoVacante,
                statusPublicada,
                idUsuarioResponsable,
                nombreCliente,
                idEmpresaContratante,
                searchTerm,
                pageable
        );
    }
    
    public Page<VacanteConsultaResponse> listarVacantes(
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
    ) {
        Page<VacanteMj> vacantesPage = vacantePort.findAllWithFilters(
                idCliente,
                idEstatusVacante,
                idTipoPosicion,
                idTipoVacante,
                statusPublicada,
                idUsuarioResponsable,
                nombreCliente,
                idEmpresaContratante,
                searchTerm,
                pageable
        );

        return vacantesPage.map(VacanteWebMapper::toVacanteDto);
    }


    public VacanteConsultaResponse obtenerVacantePorId(Long id) {
        VacanteMj vacante = obtenerPorId(id);
        return VacanteWebMapper.toVacanteDto(vacante);
    }
    
    
}