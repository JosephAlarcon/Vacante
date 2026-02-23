package com.mcllent.ats.vacante.infrastructure.adapter.in.web;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.context.MessageSource;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.mcllent.ats.vacante.application.service.CandidatoService;
import com.mcllent.ats.vacante.application.service.VacanteService;
import com.mcllent.ats.vacante.application.service.VacanteServiceMj;
import com.mcllent.ats.vacante.domain.model.Vacante;
import com.mcllent.ats.vacante.domain.model.VacanteEstatusCandidato;
import com.mcllent.ats.vacante.domain.port.out.CandidatoRepositoryPort;
import com.mcllent.ats.vacante.infrastructure.adapter.in.web.dto.ApiResponseDto;
import com.mcllent.ats.vacante.infrastructure.adapter.in.web.dto.AsignarCandidatoRequest;
import com.mcllent.ats.vacante.infrastructure.adapter.in.web.dto.AsignarPosicionRequest;
import com.mcllent.ats.vacante.infrastructure.adapter.in.web.dto.CambiarEstadoCandidatoRequest;
import com.mcllent.ats.vacante.infrastructure.adapter.in.web.dto.CandidatoResponse;
import com.mcllent.ats.vacante.infrastructure.adapter.in.web.dto.ChangeStatusRequest;
import com.mcllent.ats.vacante.infrastructure.adapter.in.web.dto.EstatusResponse;
import com.mcllent.ats.vacante.infrastructure.adapter.in.web.dto.PageResponseDto;
import com.mcllent.ats.vacante.infrastructure.adapter.in.web.dto.VacanteConsultaResponse;
import com.mcllent.ats.vacante.infrastructure.adapter.in.web.dto.VacanteEstadoRequest;
import com.mcllent.ats.vacante.infrastructure.adapter.in.web.dto.VacanteEstadoResponse;
import com.mcllent.ats.vacante.infrastructure.adapter.in.web.dto.VacanteEstatusCandidatoResponse;
import com.mcllent.ats.vacante.infrastructure.adapter.in.web.dto.VacanteRequest;
import com.mcllent.ats.vacante.infrastructure.adapter.in.web.dto.VacanteResponse;
import com.mcllent.ats.vacante.infrastructure.adapter.in.web.exception.CambioEstadoInvalidoException;
import com.mcllent.ats.vacante.infrastructure.adapter.in.web.exception.VacanteNotFoundException;
import com.mcllent.ats.vacante.infrastructure.adapter.out.persistence.mapper.VacanteMapper;

import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestController
@RequestMapping("/api/vacante")
@RequiredArgsConstructor
public class VacanteController {

	private final VacanteService vacanteService;
	private final VacanteServiceMj vacanteServiceMj;
	private final MessageSource messageSource;
	private final CandidatoService candidatoService;
	private final CandidatoRepositoryPort candidatoRepository;

	@PostMapping
	public ResponseEntity<ApiResponseDto<VacanteResponse>> nuevaVacante(
			@RequestBody VacanteRequest request) {
		
		Vacante creado = vacanteService
				.crear(VacanteMapper.requestToDomain(request), request.siglas());
		
		String mensaje = messageSource
				.getMessage("vacante.creado", null, LocaleContextHolder.getLocale());
		
		return ResponseEntity.status(HttpStatus.CREATED)
				.body(new ApiResponseDto<>(true, mensaje, VacanteMapper.domainToRequest(creado)));
	}
	
	@PutMapping
	public ResponseEntity<ApiResponseDto<VacanteResponse>> actualizarVacante(@RequestBody VacanteRequest request) {
		try {
			log.info("Iniciando actualización de vacante - ID: {}", request.idVacante());

			Vacante datosNuevos = VacanteMapper.requestToDomain(request);
			
			if (datosNuevos.idVacante() == null) {
				log.warn("Intento de actualización fallido: ID de vacante es nulo");
				return ResponseEntity.badRequest().body(
					new ApiResponseDto<>(false, "ID de vacante es obligatorio", null)
				);
			}

			log.info("Procesando actualización en servicio para ID: {}", datosNuevos.idVacante());
			Vacante actualizado = vacanteService.actualizar(datosNuevos.idVacante(), datosNuevos);
			
			String mensaje = messageSource.getMessage("vacante.actualizado", null, LocaleContextHolder.getLocale());
			
			log.info("Vacante actualizada correctamente - ID: {}", datosNuevos.idVacante());
			return ResponseEntity.ok(
				new ApiResponseDto<>(true, mensaje, VacanteMapper.domainToRequest(actualizado))
			);

		} catch (VacanteNotFoundException e) {
			log.error("Vacante no encontrada para actualizar: {}", e.getMessage());
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body(
				new ApiResponseDto<>(false, e.getMessage(), null)
			);
		} catch (Exception e) {
			log.error("Error crítico en actualizarVacante: {}", e.getMessage(), e);
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(
				new ApiResponseDto<>(false, "Error al procesar la actualización de la vacante", null)
			);
		}
	}
	
	@GetMapping
	public ResponseEntity<ApiResponseDto<PageResponseDto<VacanteConsultaResponse>>> listarVacantes(
			@RequestParam(required = false) Long id,
			@RequestParam(required = false) Long idCliente,
			@RequestParam(required = false) Long idEstatusVacante,
			@RequestParam(required = false) Long idTipoPosicion,
			@RequestParam(required = false) Long idTipoVacante,
			@RequestParam(required = false) Boolean statusPublicada,
			@RequestParam(required = false) Long idUsuarioResponsable,
			@RequestParam(required = false) String nombreCliente,
			@RequestParam(required = false) Integer idEmpresaContratante,
			@RequestParam(required = false) String searchTerm,
			@RequestParam(defaultValue = "0") Integer page,
			@RequestParam(defaultValue = "15") Integer size,
			@RequestParam(defaultValue = "fechaCreacion") String sortBy,
			@RequestParam(defaultValue = "desc") String sortDir,
			HttpServletRequest httpRequest) {

		try {
			log.info("Iniciando consulta de vacantes - ID: {}, Página: {}", id, page);

			if (id != null) {
				log.info("Obteniendo vacante específica con ID: {}", id);
				VacanteConsultaResponse vacante = vacanteServiceMj.obtenerVacantePorId(id);

				List<VacanteEstatusCandidatoResponse> candidatos = candidatoRepository
						.findByVacanteActivos(vacante.idVacante().intValue()).stream()
						.map(vec -> new VacanteEstatusCandidatoResponse(vec.idVacanteCandidato(), vec.idVacante(),
								vec.idCandidato(),
								candidatoRepository.findCandidatoById(vec.idCandidato())
										.map(c -> (c.nombre() + " "
												+ (c.apellidoPaterno() != null ? c.apellidoPaterno() : "") + " "
												+ (c.apellidoMaterno() != null ? c.apellidoMaterno() : "")).trim())
										.orElse("Desconocido"),
								candidatoRepository.findEstatusById(vec.idEstatusCandidato()).map(e -> e.nombre())
										.orElse("Desconocido"),
								vec.email(), vec.telefono(), vec.cvUrl(), vec.fechaUltimoEstatus(), vec.status(),
								vec.fechaCreacion()))
						.collect(Collectors.toList());

				VacanteConsultaResponse vacanteConCandidatos = new VacanteConsultaResponse(vacante.idVacante(),
						vacante.ticket(), vacante.nombreVacante(), vacante.estadoVacante(), vacante.tipoPosicion(),
						vacante.tipoVacante(), vacante.statusPublicada(), vacante.nombreCliente(),
						vacante.idEmpresaContratante(), vacante.responsable(), vacante.fechaLimite(),
						vacante.fechaCreacion(), vacante.numeroPosiciones(), vacante.idCliente(), vacante.idTipoPosicion(),
						vacante.idTipoVacante(), vacante.idEstatusVacante(), vacante.idUsuarioResponsable(),
						vacante.nombreArea(), vacante.perfilSolicitado(), vacante.nivelExperiencia(),
						vacante.empresaContratante(), vacante.tecnologias(), vacante.herramientas(), vacante.funciones(),
						vacante.certificaciones(), vacante.horarioTrabajo(), vacante.lugarTrabajo(),
						vacante.modalidadTrabajo(), vacante.duracionContrato(), vacante.edadSugerida(), vacante.genero(),
						vacante.comentariosAdicionales(), vacante.tarifa(), vacante.esquemaContratacion(),
						vacante.tipoRequerimiento(), vacante.descRequerimientoPublicar(), vacante.publicarCampo(),
						vacante.fechaActualizacion(), vacante.formacion(), vacante.formacionComplementaria(),
						vacante.reingreso(), vacante.nombreProyecto(), vacante.descRequerimiento(), vacante.status(),
						candidatos, candidatos.size());

				PageResponseDto<VacanteConsultaResponse> pageResponse = new PageResponseDto<>(
						List.of(vacanteConCandidatos), 0, 1, 1L, 1, true, true
				);
				
				return ResponseEntity.ok(
					new ApiResponseDto<>(true, "Detalle de vacante obtenido correctamente", pageResponse)
				);
			}

			if (!sortDir.equalsIgnoreCase("asc") && !sortDir.equalsIgnoreCase("desc")) {
				return ResponseEntity.badRequest().body(
					new ApiResponseDto<>(false, "La dirección de ordenamiento debe ser 'asc' o 'desc'", null)
				);
			}

			Sort sort = sortDir.equalsIgnoreCase("asc") ? Sort.by(sortBy).ascending() : Sort.by(sortBy).descending();
			Pageable pageable = PageRequest.of(page, size, sort);

			Page<VacanteConsultaResponse> vacantesPage = vacanteServiceMj.listarVacantes(
					idCliente, idEstatusVacante, idTipoPosicion, idTipoVacante,
					statusPublicada, idUsuarioResponsable, nombreCliente,
					idEmpresaContratante, searchTerm, pageable
			);

			List<VacanteConsultaResponse> vacantesConConteo = vacantesPage.getContent().stream()
					.map(v -> new VacanteConsultaResponse(v.idVacante(), v.ticket(), v.nombreVacante(), v.estadoVacante(),
							v.tipoPosicion(), v.tipoVacante(), v.statusPublicada(), v.nombreCliente(),
							v.idEmpresaContratante(), v.responsable(), v.fechaLimite(), v.fechaCreacion(),
							v.numeroPosiciones(), v.idCliente(), v.idTipoPosicion(), v.idTipoVacante(),
							v.idEstatusVacante(), v.idUsuarioResponsable(), v.nombreArea(), v.perfilSolicitado(),
							v.nivelExperiencia(), v.empresaContratante(), v.tecnologias(), v.herramientas(), v.funciones(),
							v.certificaciones(), v.horarioTrabajo(), v.lugarTrabajo(), v.modalidadTrabajo(),
							v.duracionContrato(), v.edadSugerida(), v.genero(), v.comentariosAdicionales(), v.tarifa(),
							v.esquemaContratacion(), v.tipoRequerimiento(), v.descRequerimientoPublicar(),
							v.publicarCampo(), v.fechaActualizacion(), v.formacion(), v.formacionComplementaria(),
							v.reingreso(), v.nombreProyecto(), v.descRequerimiento(), v.status(), null,
							(int) candidatoRepository.countPosicionesOcupadas(v.idVacante().intValue())))
					.collect(Collectors.toList());

			PageResponseDto<VacanteConsultaResponse> pageResponse = new PageResponseDto<>(
					vacantesConConteo, vacantesPage.getNumber(), vacantesPage.getSize(),
					vacantesPage.getTotalElements(), vacantesPage.getTotalPages(),
					vacantesPage.isFirst(), vacantesPage.isLast());

			String mensaje = obtenerMensajeListado(vacantesPage, searchTerm, idCliente, idEstatusVacante, httpRequest);
			
			log.info("Consulta finalizada. Elementos encontrados: {}", vacantesPage.getTotalElements());
			return ResponseEntity.ok(new ApiResponseDto<>(true, mensaje, pageResponse));

		} catch (VacanteNotFoundException e) {
			log.error("Vacante no encontrada: {}", e.getMessage());
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body(
				new ApiResponseDto<>(false, e.getMessage(), null)
			);
		} catch (Exception e) {
			log.error("Error crítico en listarVacantes: {}", e.getMessage(), e);
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(
				new ApiResponseDto<>(false, "Error al procesar la solicitud", null)
			);
		}
	}

	private String obtenerMensajeListado(
			Page<VacanteConsultaResponse> page,
			String searchTerm,
			Long idCliente,
			Long idEstatus,
			HttpServletRequest httpRequest) {
		
		if (page.isEmpty()) {
			if (searchTerm != null || idCliente != null || idEstatus != null) {
				return messageSource.getMessage("vacante.busqueda_sin_resultados", null, httpRequest.getLocale());
			}
			return messageSource.getMessage("vacante.no_encontradas", null, httpRequest.getLocale());
		}
		
		return messageSource.getMessage("vacante.listado", null, httpRequest.getLocale());
	}
	
	@PatchMapping("/estado")
	public ResponseEntity<ApiResponseDto<VacanteEstadoResponse>> cambiarEstado(
			@RequestBody VacanteEstadoRequest request) {

		Vacante vacanteActual = vacanteService.obtenerPorId(request.idVacante());
		Long estadoActualId = vacanteActual.idEstatusVacante();

		if (request.idEstadoNuevo() == 1) {
			throw new CambioEstadoInvalidoException("No es posible volver a establecer una vacante como Nueva");
		}

		if (estadoActualId == 7 && request.idEstadoNuevo() != 7
				&& (request.motivo() == null || request.motivo().trim().isEmpty())) {
			throw new CambioEstadoInvalidoException(
					"Se requiere registrar el motivo al cambiar el estado de una vacante Cancelada");
		}

		if (request.idEstadoNuevo() == 4
				&& (request.aceptarCambioCubierta() == null || !request.aceptarCambioCubierta())) {

			VacanteEstadoResponse confirmacion = new VacanteEstadoResponse(request.idVacante(),
					vacanteActual.nombreVacante(), estadoActualId.intValue(), vacanteActual.estatusVacanteNombre(),
					request.idEstadoNuevo(), "Cubierta", null, null, true,
					"La vacante está a punto de marcarse como Cubierta. ¿Está seguro de realizar este cambio?");

			return ResponseEntity.ok(new ApiResponseDto<>(true, confirmacion.mensajeConfirmacion(), confirmacion));
		}

		Vacante vacanteActualizada = vacanteService.cambiarEstado(request.idVacante(), request.idEstadoNuevo());
		String mensaje = messageSource.getMessage("vacante.estado.cambiado", null, LocaleContextHolder.getLocale());

		VacanteEstadoResponse response = new VacanteEstadoResponse(vacanteActualizada.idVacante(),
				vacanteActualizada.nombreVacante(), estadoActualId.intValue(), vacanteActual.estatusVacanteNombre(),
				vacanteActualizada.idEstatusVacante().intValue(), vacanteActualizada.estatusVacanteNombre(),
				request.motivo(), "Estado cambiado exitosamente", false, null);

		return ResponseEntity.ok(new ApiResponseDto<>(true, mensaje, response));
	}

	@PatchMapping("/status")
	public ResponseEntity<ApiResponseDto<Void>> cambiarStatusVacante(@RequestBody ChangeStatusRequest request) {

		vacanteService.deshabilitarVacante(request.idVacante());
		String mensaje = messageSource.getMessage("vacante.deshabilitado", null, LocaleContextHolder.getLocale());

		return ResponseEntity.ok(new ApiResponseDto<>(true, mensaje, null));
	}

	// =================== CANDIDATOS ===================

	@GetMapping("/candidato")
	public ResponseEntity<ApiResponseDto<List<CandidatoResponse>>> buscarCandidatos(@RequestParam String term,
			@RequestParam Integer idVacante) {

		List<CandidatoResponse> resultados = candidatoService.buscarDisponiblesParaVacante(term, idVacante).stream()
				.map(c -> new CandidatoResponse(c.idCandidato(),
						(c.nombre() + " " + (c.apellidoPaterno() != null ? c.apellidoPaterno() : "") + " "
								+ (c.apellidoMaterno() != null ? c.apellidoMaterno() : "")).trim(),
						c.email(), c.telefono(), c.cvUrl()))
				.collect(Collectors.toList());

		return ResponseEntity.ok(new ApiResponseDto<>(true, "Búsqueda exitosa", resultados));
	}

	@GetMapping("/candidato/estatus")
	public ResponseEntity<ApiResponseDto<List<EstatusResponse>>> getCandidatoEstatus() {

		List<EstatusResponse> estatus = candidatoRepository.findAllEstatus().stream()
				.map(e -> new EstatusResponse(e.idEstatusCandidato(), e.nombre(), e.esEstadoFinal()))
				.collect(Collectors.toList());

		String mensaje = messageSource.getMessage("estatus.listado", null, LocaleContextHolder.getLocale());
		return ResponseEntity.ok(new ApiResponseDto<>(true, mensaje, estatus));
	}

	@PostMapping("/candidato")
	public ResponseEntity<ApiResponseDto<VacanteEstatusCandidatoResponse>> asignarCandidato(
			@RequestBody AsignarCandidatoRequest request) {

		VacanteEstatusCandidato resultado = candidatoService.asignarCandidatoAVacante(request.idCandidato(),
				request.idVacante());
		String mensaje = messageSource.getMessage("candidato.asignado", null, LocaleContextHolder.getLocale());

		return ResponseEntity.status(HttpStatus.CREATED)
				.body(new ApiResponseDto<>(true, mensaje, toVacanteEstatusCandidatoResponse(resultado)));
	}

	@PatchMapping("/candidato/{idVacanteCandidato}/estado")
	public ResponseEntity<ApiResponseDto<VacanteEstatusCandidatoResponse>> cambiarEstadoCandidato(
			@PathVariable Integer idVacanteCandidato, @RequestBody CambiarEstadoCandidatoRequest request) {

		VacanteEstatusCandidato resultado = candidatoService.cambiarEstadoCandidato(idVacanteCandidato,
				request.idNuevoEstatus(), request.motivo());
		String mensaje = messageSource.getMessage("candidato.estado.cambiado", null, LocaleContextHolder.getLocale());

		return ResponseEntity.ok(new ApiResponseDto<>(true, mensaje, toVacanteEstatusCandidatoResponse(resultado)));
	}

	@PostMapping("/candidato/posicion")
	public ResponseEntity<ApiResponseDto<Void>> asignarCandidatoAPosicion(@RequestBody AsignarPosicionRequest request) {

		candidatoService.asignarCandidatoAPosicion(request.idCandidato(), request.idPosicion());
		String mensaje = messageSource.getMessage("candidato.posicion.asignada", null, LocaleContextHolder.getLocale());

		return ResponseEntity.status(HttpStatus.CREATED).body(new ApiResponseDto<>(true, mensaje, null));
	}

	private VacanteEstatusCandidatoResponse toVacanteEstatusCandidatoResponse(VacanteEstatusCandidato domain) {
		String nombreCandidato = candidatoRepository.findCandidatoById(domain.idCandidato())
				.map(c -> (c.nombre() + " " + (c.apellidoPaterno() != null ? c.apellidoPaterno() : "") + " "
						+ (c.apellidoMaterno() != null ? c.apellidoMaterno() : "")).trim())
				.orElse("Desconocido");

		String nombreEstatus = candidatoRepository.findEstatusById(domain.idEstatusCandidato()).map(e -> e.nombre())
				.orElse("Desconocido");

		return new VacanteEstatusCandidatoResponse(domain.idVacanteCandidato(), domain.idVacante(),
				domain.idCandidato(), nombreCandidato, nombreEstatus, domain.email(), domain.telefono(), domain.cvUrl(),
				domain.fechaUltimoEstatus(), domain.status(), domain.fechaCreacion());
	}
}