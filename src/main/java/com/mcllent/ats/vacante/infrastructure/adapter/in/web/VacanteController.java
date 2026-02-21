package com.mcllent.ats.vacante.infrastructure.adapter.in.web;

import java.util.List;

import org.springframework.context.MessageSource;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.mcllent.ats.vacante.application.service.VacanteService;
import com.mcllent.ats.vacante.application.service.VacanteServiceMj;
import com.mcllent.ats.vacante.domain.model.Vacante;
import com.mcllent.ats.vacante.infrastructure.adapter.in.web.dto.ApiResponseDto;
import com.mcllent.ats.vacante.infrastructure.adapter.in.web.dto.PageResponseDto;
import com.mcllent.ats.vacante.infrastructure.adapter.in.web.dto.VacanteConsultaResponse;
import com.mcllent.ats.vacante.infrastructure.adapter.in.web.dto.VacanteRequest;
import com.mcllent.ats.vacante.infrastructure.adapter.in.web.dto.VacanteResponse;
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
	
	@PostMapping
	public ResponseEntity<ApiResponseDto<VacanteResponse>> nuevaVacante(
			@RequestBody VacanteRequest request) {
		 
		Vacante creado = vacanteService
				.crear(VacanteMapper.requestToDomain(request), request.siglas());
		
		String mensaje = messageSource
				.getMessage("vacante.creado", null, LocaleContextHolder.getLocale());
		
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new ApiResponseDto<>(true, mensaje, 
                		VacanteMapper.domainToRequest(creado)));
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
                VacanteConsultaResponse vacanteCompleta = vacanteServiceMj.obtenerVacantePorId(id);
                
                PageResponseDto<VacanteConsultaResponse> pageResponse = new PageResponseDto<>(
                        List.of(vacanteCompleta),
                        0, 1, 1L, 1, true, true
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

            PageResponseDto<VacanteConsultaResponse> pageResponse = new PageResponseDto<>(
                    vacantesPage.getContent(),
                    vacantesPage.getNumber(),
                    vacantesPage.getSize(),
                    vacantesPage.getTotalElements(),
                    vacantesPage.getTotalPages(),
                    vacantesPage.isFirst(),
                    vacantesPage.isLast()
            );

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
	    
}



