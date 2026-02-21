package com.mcllent.ats.vacante.infrastructure.adapter.in.web.exception;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.mcllent.ats.vacante.infrastructure.adapter.in.web.dto.ApiResponseDto;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiResponseDto<Void>> handleGeneral(Exception ex) {

    	ex.printStackTrace(); 
        
        return ResponseEntity.status(500)
                .body(new ApiResponseDto<>(false, "Error: " + ex.getMessage(), null));
    }
}