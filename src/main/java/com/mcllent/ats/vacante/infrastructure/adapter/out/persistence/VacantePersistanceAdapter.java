package com.mcllent.ats.vacante.infrastructure.adapter.out.persistence;

import java.time.LocalDateTime;
import java.util.Optional;

import org.springframework.stereotype.Repository;

import com.mcllent.ats.vacante.domain.model.Vacante;
import com.mcllent.ats.vacante.domain.port.out.TicketRepositoryPort;
import com.mcllent.ats.vacante.domain.port.out.VacanteRepositoryPort;
import com.mcllent.ats.vacante.infrastructure.adapter.in.web.dto.RequestSiglas;
import com.mcllent.ats.vacante.infrastructure.adapter.out.persistence.entity.CatEstatusVacanteEntity;
import com.mcllent.ats.vacante.infrastructure.adapter.out.persistence.entity.CatTipoPosicionEntity;
import com.mcllent.ats.vacante.infrastructure.adapter.out.persistence.entity.CatTipoVacanteEntity;
import com.mcllent.ats.vacante.infrastructure.adapter.out.persistence.entity.ClienteEntity;
import com.mcllent.ats.vacante.infrastructure.adapter.out.persistence.entity.UsuarioEntity;
import com.mcllent.ats.vacante.infrastructure.adapter.out.persistence.entity.VacanteEntity;
import com.mcllent.ats.vacante.infrastructure.adapter.out.persistence.entity.VacanteSeleccionContratacionEntity;
import com.mcllent.ats.vacante.infrastructure.adapter.out.persistence.mapper.SeleccionMapper;
import com.mcllent.ats.vacante.infrastructure.adapter.out.persistence.mapper.VacanteMapper;
import com.mcllent.ats.vacante.infrastructure.adapter.out.persistence.repository.CatEstatusVacanteJpaRepository;
import com.mcllent.ats.vacante.infrastructure.adapter.out.persistence.repository.CatTipoPosicionJpaRepository;
import com.mcllent.ats.vacante.infrastructure.adapter.out.persistence.repository.CatTipoVacanteJpaRepository;
import com.mcllent.ats.vacante.infrastructure.adapter.out.persistence.repository.ClienteJpaRepository;
import com.mcllent.ats.vacante.infrastructure.adapter.out.persistence.repository.UsuarioJpaRepository;
import com.mcllent.ats.vacante.infrastructure.adapter.out.persistence.repository.VacanteJpaRepository;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Repository
@RequiredArgsConstructor
public class VacantePersistanceAdapter implements VacanteRepositoryPort {
	
	private final VacanteJpaRepository vacanteJpaRepository;
	private final CatEstatusVacanteJpaRepository catEstatusVacanteJpaRepository;
	private final CatTipoPosicionJpaRepository catTipoPosicionJpaRepository;
	private final CatTipoVacanteJpaRepository catTipoVacanteJpaRepository;
	private final ClienteJpaRepository clienteJpaRepository;
	private final UsuarioJpaRepository usuarioJpaRepository;
	private final TicketRepositoryPort ticketRepositoryPort;

	@Override
	public Vacante crear(Vacante vacante, RequestSiglas siglas) {
		
		VacanteEntity vacanteEntity = VacanteMapper.toEntity(vacante);
		
		ClienteEntity cliente = clienteJpaRepository
				.findById(vacante.idCliente().intValue()).orElseThrow();
		
		UsuarioEntity usuario = usuarioJpaRepository
				.findById(vacante.idUsuario().longValue()).orElseThrow();
		
		CatTipoPosicionEntity tipoPosicion = catTipoPosicionJpaRepository
				.findById(vacante.idTipoPosicion().intValue()).orElseThrow();
		
		CatTipoVacanteEntity tipoVacante = catTipoVacanteJpaRepository
				.findById(vacante.idTipoVacante().longValue()).orElseThrow();
		
		CatEstatusVacanteEntity estatusVacante = catEstatusVacanteJpaRepository
				.findById(vacante.idEstatusVacante().intValue()).orElseThrow();
		
		VacanteSeleccionContratacionEntity seleccionEntity = SeleccionMapper
				.toDomain(vacante.seleccion());
		
		vacanteEntity.setCliente(cliente);
		vacanteEntity.setUsuario(usuario);
		vacanteEntity.setTipoPosicion(tipoPosicion);
		vacanteEntity.setTipoVacante(tipoVacante);
		vacanteEntity.setEstatusVacante(estatusVacante);
		
		seleccionEntity.setVacante(vacanteEntity);
		vacanteEntity.setSeleccion(seleccionEntity);
		vacanteEntity.setTicket(generarCodigoTicket(siglas.siglas(), siglas.siglasEmpresa(), siglas.siglasVacante()));
		
		return VacanteMapper.toDomain(vacanteJpaRepository.save(vacanteEntity));
	}
	
	@Transactional
	@Override
	public Vacante actualizar(Vacante vacante) {
		VacanteEntity vacanteEntity = vacanteJpaRepository.findById(vacante.idVacante()).orElseThrow();
		
		vacanteEntity.setIdVacante(vacante.idVacante());
		vacanteEntity.setNombreVacante(vacante.nombreVacante());
		vacanteEntity.setFormacion(vacante.formacion());
		vacanteEntity.setFormacionComplementaria(vacante.formacionComplementaria());
		vacanteEntity.setEdadSugerida(vacante.edadSugerida());
		vacanteEntity.setGenero(vacante.genero());
		vacanteEntity.setTiempoExperiencia(vacante.tiempoExperiencia());
		vacanteEntity.setHorarioTrabajo(vacante.horarioTrabajo());
		vacanteEntity.setModalidadTrabajo(vacante.modalidadTrabajo());
		vacanteEntity.setLugarTrabajo(vacante.lugarTrabajo());
		vacanteEntity.setDuracionContrato(vacante.duracionContrato());
		vacanteEntity.setFechaLimite(vacante.fechaLimite());
		vacanteEntity.setReingreso(vacante.reingreso());
		vacanteEntity.setNombreArea(vacante.nombreArea());
		vacanteEntity.setNombreProyecto(vacante.nombreProyecto());
		vacanteEntity.setNumeroPosiciones(vacante.numeroPosiciones());
		vacanteEntity.setComentariosAdicionales(vacante.comentariosAdicionales());
		vacanteEntity.setIdUsuarioResponsable(vacante.idUsuarioResponsable().intValue());
		vacanteEntity.setStatusPublicada(vacante.statusPublicada());
		vacanteEntity.setDescRequerimiento(vacante.descRequerimiento());
		vacanteEntity.setFechaCreacion(vacante.fechaCreacion());
		vacanteEntity.setFechaActualizacion(vacante.fechaActualizacion());
		vacanteEntity.setTicket(vacante.ticket());
		vacanteEntity.setNombreCliente(vacante.nombreCliente());
		vacanteEntity.setIdEmpresaContratante(vacante.idEmpresaContratante());
		vacanteEntity.setPublicarCampo(vacante.publicarCampo());
		vacanteEntity.setTipoRequerimiento(Integer.parseInt(vacante.tipoRequerimiento()));
		vacanteEntity.setDescRequerimientoPublicar(vacante.descRequerimientoPublicar());
		vacanteEntity.setTecnologias(vacante.tecnologias());
		vacanteEntity.setHerramientas(vacante.herramientas());
		vacanteEntity.setCertificaciones(vacante.certificaciones());
		vacanteEntity.setFunciones(vacante.funciones());
		vacanteEntity.setTarifa(vacante.tarifa());
		vacanteEntity.setEsquemaCotizacion(vacante.esquemaContratacion());
		
		vacanteEntity.getSeleccion().setNumeroEntrevistas(vacante.seleccion().numeroEntrevistas());
		vacanteEntity.getSeleccion().setModalidad(vacante.seleccion().modalidad());
		vacanteEntity.getSeleccion().setExamenPruebaTecnica(vacante.seleccion().examenPruebaTecnica());
		vacanteEntity.getSeleccion().setLimiteCobertura(vacante.seleccion().limiteCobertura());
		vacanteEntity.getSeleccion().setCaracteristicasEquipoTrabajo(vacante.seleccion().caracteristicasEquipoTrabajo());
		vacanteEntity.getSeleccion().setStatus(vacante.seleccion().status());
		vacanteEntity.getSeleccion().setFechaCreacion(vacante.seleccion().fechaCreacion());
		vacanteEntity.getSeleccion().setPublicarCampo(vacante.seleccion().publicarCampo());
		vacanteEntity.getSeleccion().setVacante(vacanteEntity.getSeleccion().getVacante());
        
		ClienteEntity cliente = clienteJpaRepository
				.findById(vacante.idCliente().intValue()).orElseThrow();
		
		UsuarioEntity usuario = usuarioJpaRepository
				.findById(vacante.idUsuario().longValue()).orElseThrow();
		
		CatTipoPosicionEntity tipoPosicion = catTipoPosicionJpaRepository
				.findById(vacante.idTipoPosicion().intValue()).orElseThrow();
		
		CatTipoVacanteEntity tipoVacante = catTipoVacanteJpaRepository
				.findById(vacante.idTipoVacante().longValue()).orElseThrow();
		
		CatEstatusVacanteEntity estatusVacante = catEstatusVacanteJpaRepository
				.findById(vacante.idEstatusVacante().intValue()).orElseThrow();
		
		vacanteEntity.setCliente(cliente);
		vacanteEntity.setUsuario(usuario);
		vacanteEntity.setTipoPosicion(tipoPosicion);
		vacanteEntity.setTipoVacante(tipoVacante);
		vacanteEntity.setEstatusVacante(estatusVacante);
		
		return VacanteMapper.toDomain(vacanteEntity);
	}
	
	private String generarCodigoTicket(String siglas, String siglasEmpresa, String siglasVacante) {
        String prefijo = String.format("%s-%s%s", siglas, siglasEmpresa, siglasVacante);
        int secuencia = ticketRepositoryPort.obtenerSiguienteSecuencia(prefijo);
        return String.format("%s-%04d", prefijo, secuencia);
    }
	
	@Override
    public Vacante cambiarEstado(Long idVacante, Integer nuevoEstadoId) {

        VacanteEntity vacante = vacanteJpaRepository
        		.findById(idVacante).orElseThrow();
        
        CatEstatusVacanteEntity nuevoEstado = catEstatusVacanteJpaRepository
        		.findById(nuevoEstadoId).orElseThrow();
        
        vacante.setEstatusVacante(nuevoEstado);
        vacante.setFechaActualizacion(LocalDateTime.now());
        
        VacanteEntity actualizada = vacanteJpaRepository.save(vacante);
        
        return VacanteMapper.toDomain(actualizada);
    }
	
	public Optional<Vacante> findById(Long id) {
	    return vacanteJpaRepository.findById(id)
	            .map(VacanteMapper::toDomain);
	}
	
	@Override
	public void deshabilitarVacante(Long id) {
	    VacanteEntity vacante = vacanteJpaRepository
	    		.findById(id).orElseThrow();
	    
	    vacante.setStatus(false);
	    vacante.setFechaActualizacion(LocalDateTime.now());
	    vacanteJpaRepository.save(vacante);
	}

	
}
