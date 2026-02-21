package com.mcllent.ats.vacante.infrastructure.adapter.out.persistence;

import org.springframework.stereotype.Repository;

import com.mcllent.ats.vacante.domain.port.out.TicketRepositoryPort;

import jakarta.persistence.EntityManager;
import jakarta.persistence.NoResultException;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;

@Repository
public class TicketJpaAdapter implements TicketRepositoryPort {
    
    @PersistenceContext
    private EntityManager entityManager;

    @Transactional
    @Override
    public int obtenerSiguienteSecuencia(String prefijo) {
        String sql = "UPDATE db_app.control_secuencia_ticket " +
                     "SET ultimo_valor = ultimo_valor + 1 " +
                     "OUTPUT INSERTED.ultimo_valor " +
                     "WHERE nomenclatura_prefijo = :prefijo";
        
        try {
            return (int) entityManager.createNativeQuery(sql)
                    .setParameter("prefijo", prefijo)
                    .getSingleResult();
        } catch (NoResultException e) {
            entityManager.createNativeQuery(
                "INSERT INTO db_app.control_secuencia_ticket (nomenclatura_prefijo, ultimo_valor) VALUES (:prefijo, 1)")
                .setParameter("prefijo", prefijo)
                .executeUpdate();
            return 1;
        }
    }
}