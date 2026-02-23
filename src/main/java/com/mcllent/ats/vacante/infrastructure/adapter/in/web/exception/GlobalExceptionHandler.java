package com.mcllent.ats.vacante.infrastructure.adapter.in.web.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.mcllent.ats.vacante.infrastructure.adapter.in.web.dto.ApiResponseDto;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(VacanteNotFoundException.class)
    public ResponseEntity<ApiResponseDto<Void>> handleVacanteNotFound(VacanteNotFoundException ex) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(new ApiResponseDto<>(false, ex.getMessage(), null));
    }

    @ExceptionHandler(CambioEstadoInvalidoException.class)
    public ResponseEntity<ApiResponseDto<Void>> handleCambioEstadoInvalido(CambioEstadoInvalidoException ex) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(new ApiResponseDto<>(false, ex.getMessage(), null));
    }

    @ExceptionHandler(CandidatoYaAsignadoException.class)
    public ResponseEntity<ApiResponseDto<Void>> handleCandidatoYaAsignado(CandidatoYaAsignadoException ex) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(new ApiResponseDto<>(false, ex.getMessage(), null));
    }

    @ExceptionHandler(CandidatoInactivoException.class)
    public ResponseEntity<ApiResponseDto<Void>> handleCandidatoInactivo(CandidatoInactivoException ex) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(new ApiResponseDto<>(false, ex.getMessage(), null));
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiResponseDto<Void>> handleGeneral(Exception ex) {
        
        ex.printStackTrace(); 
        
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(new ApiResponseDto<>(false, "Error: " + ex.getMessage(), null));
    }
}
