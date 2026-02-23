package com.mcllent.ats.vacante.domain.port.out;

public interface TicketRepositoryPort {
    int obtenerSiguienteSecuencia(String prefijo);
}