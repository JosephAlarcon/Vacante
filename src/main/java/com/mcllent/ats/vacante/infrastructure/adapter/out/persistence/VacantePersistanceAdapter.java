package com.mcllent.ats.vacante.infrastructure.adapter.out.persistence;

import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.annotation.Propagation;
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

		ClienteEntity cliente = clienteJpaRepository.findById(vacante.idCliente().intValue()).orElseThrow();

		UsuarioEntity usuario = usuarioJpaRepository.findById(vacante.idUsuario().longValue()).orElseThrow();

		CatTipoPosicionEntity tipoPosicion = catTipoPosicionJpaRepository.findById(vacante.idTipoPosicion().intValue())
				.orElseThrow();

		CatTipoVacanteEntity tipoVacante = catTipoVacanteJpaRepository.findById(vacante.idTipoVacante().longValue())
				.orElseThrow();

		CatEstatusVacanteEntity estatusVacante = catEstatusVacanteJpaRepository
				.findById(vacante.idEstatusVacante().intValue()).orElseThrow();

		VacanteSeleccionContratacionEntity seleccionEntity = SeleccionMapper.toDomain(vacante.seleccion());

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

	@Transactional(propagation = Propagation.REQUIRES_NEW)
	@Override
	public Vacante actualizar(Vacante vacante) {
		VacanteEntity vacanteEntity = vacanteJpaRepository.findById(vacante.idVacante())
				.orElseThrow(() -> new RuntimeException("No existe la vacante con ID: " + vacante.idVacante()));

		if (vacante.nombreVacante() != null && !vacante.nombreVacante().isBlank()) {
			vacanteEntity.setNombreVacante(vacante.nombreVacante());
		}

		if (vacante.formacion() != null)
			vacanteEntity.setFormacion(vacante.formacion());
		if (vacante.formacionComplementaria() != null)
			vacanteEntity.setFormacionComplementaria(vacante.formacionComplementaria());
		if (vacante.edadSugerida() != null)
			vacanteEntity.setEdadSugerida(vacante.edadSugerida());
		if (vacante.genero() != null)
			vacanteEntity.setGenero(vacante.genero());
		if (vacante.tiempoExperiencia() != null)
			vacanteEntity.setTiempoExperiencia(vacante.tiempoExperiencia());
		if (vacante.horarioTrabajo() != null)
			vacanteEntity.setHorarioTrabajo(vacante.horarioTrabajo());
		if (vacante.modalidadTrabajo() != null)
			vacanteEntity.setModalidadTrabajo(vacante.modalidadTrabajo());
		if (vacante.lugarTrabajo() != null)
			vacanteEntity.setLugarTrabajo(vacante.lugarTrabajo());
		if (vacante.duracionContrato() != null)
			vacanteEntity.setDuracionContrato(vacante.duracionContrato());
		if (vacante.fechaLimite() != null)
			vacanteEntity.setFechaLimite(vacante.fechaLimite());
		if (vacante.reingreso() != null)
			vacanteEntity.setReingreso(vacante.reingreso());
		if (vacante.nombreArea() != null)
			vacanteEntity.setNombreArea(vacante.nombreArea());
		if (vacante.nombreProyecto() != null)
			vacanteEntity.setNombreProyecto(vacante.nombreProyecto());
		if (vacante.numeroPosiciones() != null)
			vacanteEntity.setNumeroPosiciones(vacante.numeroPosiciones());
		if (vacante.comentariosAdicionales() != null)
			vacanteEntity.setComentariosAdicionales(vacante.comentariosAdicionales());
		if (vacante.statusPublicada() != null)
			vacanteEntity.setStatusPublicada(vacante.statusPublicada());
		if (vacante.descRequerimiento() != null)
			vacanteEntity.setDescRequerimiento(vacante.descRequerimiento());

		vacanteEntity.setFechaActualizacion(LocalDateTime.now());

		if (vacante.ticket() != null)
			vacanteEntity.setTicket(vacante.ticket());
		if (vacante.nombreCliente() != null)
			vacanteEntity.setNombreCliente(vacante.nombreCliente());
		if (vacante.idEmpresaContratante() != null)
			vacanteEntity.setIdEmpresaContratante(vacante.idEmpresaContratante());
		if (vacante.publicarCampo() != null)
			vacanteEntity.setPublicarCampo(vacante.publicarCampo());
		if (vacante.status() != null)
			vacanteEntity.setStatus(vacante.status());
		if (vacante.descRequerimientoPublicar() != null)
			vacanteEntity.setDescRequerimientoPublicar(vacante.descRequerimientoPublicar());
		if (vacante.tecnologias() != null)
			vacanteEntity.setTecnologias(vacante.tecnologias());
		if (vacante.herramientas() != null)
			vacanteEntity.setHerramientas(vacante.herramientas());
		if (vacante.certificaciones() != null)
			vacanteEntity.setCertificaciones(vacante.certificaciones());
		if (vacante.funciones() != null)
			vacanteEntity.setFunciones(vacante.funciones());
		if (vacante.tarifa() != null)
			vacanteEntity.setTarifa(vacante.tarifa());
		if (vacante.esquemaContratacion() != null)
			vacanteEntity.setEsquemaCotizacion(vacante.esquemaContratacion());
		if (vacante.perfilSolicitado() != null)
			vacanteEntity.setPerfilSolicitado(vacante.perfilSolicitado());

		if (vacante.seleccion() != null) {
			if (vacanteEntity.getSeleccion() == null) {
				var nuevaS = new com.mcllent.ats.vacante.infrastructure.adapter.out.persistence.entity.VacanteSeleccionContratacionEntity();
				nuevaS.setVacante(vacanteEntity);
				vacanteEntity.setSeleccion(nuevaS);
			}
			var s = vacanteEntity.getSeleccion();
			if (vacante.seleccion().numeroEntrevistas() != null)
				s.setNumeroEntrevistas(vacante.seleccion().numeroEntrevistas());
			if (vacante.seleccion().modalidad() != null)
				s.setModalidad(vacante.seleccion().modalidad());
			if (vacante.seleccion().examenPruebaTecnica() != null)
				s.setExamenPruebaTecnica(vacante.seleccion().examenPruebaTecnica());
			if (vacante.seleccion().limiteCobertura() != null)
				s.setLimiteCobertura(vacante.seleccion().limiteCobertura());
			if (vacante.seleccion().caracteristicasEquipoTrabajo() != null)
				s.setCaracteristicasEquipoTrabajo(vacante.seleccion().caracteristicasEquipoTrabajo());
			if (vacante.seleccion().status() != null)
				s.setStatus(vacante.seleccion().status());
			if (vacante.seleccion().publicarCampo() != null)
				s.setPublicarCampo(vacante.seleccion().publicarCampo());
		}

		
		if (vacante.idCliente() != null) {
			vacanteEntity.setCliente(clienteJpaRepository.getReferenceById(vacante.idCliente().intValue()));
		}

		if (vacante.idUsuario() != null) {
			vacanteEntity.setUsuario(usuarioJpaRepository.getReferenceById(vacante.idUsuario().longValue()));
		}

		if (vacante.idTipoPosicion() != null) {
			vacanteEntity.setTipoPosicion(
					catTipoPosicionJpaRepository.getReferenceById(vacante.idTipoPosicion().intValue()));
		}

		if (vacante.idTipoVacante() != null) {
			vacanteEntity
					.setTipoVacante(catTipoVacanteJpaRepository.getReferenceById(vacante.idTipoVacante().longValue()));
		}

		if (vacante.idEstatusVacante() != null) {
			vacanteEntity.setEstatusVacante(
					catEstatusVacanteJpaRepository.getReferenceById(vacante.idEstatusVacante().intValue()));
		}

		VacanteEntity guardado = vacanteJpaRepository.saveAndFlush(vacanteEntity);

		if (guardado.getUsuario() != null) {
			guardado.getUsuario().setVacantes(null);
		}

		if (guardado.getCliente() != null) {
			guardado.getCliente().setVacantes(null);
		}

		return VacanteMapper.toDomain(guardado);
	}

	private String generarCodigoTicket(String siglas, String siglasEmpresa, String siglasVacante) {
		String prefijo = String.format("%s-%s%s", siglas, siglasEmpresa, siglasVacante);
		int secuencia = ticketRepositoryPort.obtenerSiguienteSecuencia(prefijo);
		return String.format("%s-%04d", prefijo, secuencia);
	}

	@Override
	public Optional<Vacante> findById(Long id) {
		return vacanteJpaRepository.findById(id).map(VacanteMapper::toDomain);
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
	
	@Override
	public void deshabilitarVacante(Long id) {
	    VacanteEntity vacante = vacanteJpaRepository
	    		.findById(id).orElseThrow();
	    
	    vacante.setStatus(false);
	    vacante.setFechaActualizacion(LocalDateTime.now());
	    vacanteJpaRepository.save(vacante);
	}

}