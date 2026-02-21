package com.mcllent.ats.vacante.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.mcllent.ats.vacante.application.service.CandidatoService;
import com.mcllent.ats.vacante.application.service.VacanteService;
import com.mcllent.ats.vacante.application.service.VacanteServiceMj;
import com.mcllent.ats.vacante.domain.port.out.CandidatoRepositoryPort;
import com.mcllent.ats.vacante.domain.port.out.VacanteRepositoryPort;
import com.mcllent.ats.vacante.domain.port.out.VacanteRepositoryPortMj;

@Configuration
public class ApplicationConfig {
    
    @Bean
    VacanteService vacanteService(VacanteRepositoryPort port) {
        return new VacanteService(port);
    }
    
    @Bean
    VacanteServiceMj vacanteServiceMj(VacanteRepositoryPortMj port) {
        return new VacanteServiceMj(port);
    }
    
    @Bean
    CandidatoService candidatoService(CandidatoRepositoryPort port) {
        return new CandidatoService(port);
    }

  
 
}