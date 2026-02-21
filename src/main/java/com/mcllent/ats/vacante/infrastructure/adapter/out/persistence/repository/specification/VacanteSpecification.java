package com.mcllent.ats.vacante.infrastructure.adapter.out.persistence.repository.specification;

import java.util.ArrayList;
import java.util.List;

import org.springframework.data.jpa.domain.Specification;

import com.mcllent.ats.vacante.infrastructure.adapter.out.persistence.entity.VacanteEntityMj;

import jakarta.persistence.criteria.Predicate;

public class VacanteSpecification {

    private VacanteSpecification() {}

    public static Specification<VacanteEntityMj> withFilters(
    		Long idCliente,
			Long idEstatusVacante,
			Long idTipoPosicion,
			Long idTipoVacante,
            Boolean statusPublicada,
            Long idUsuarioResponsable,
            String nombreCliente,
            Integer idEmpresaContratante,
            String searchTerm) {

        return (root, query, criteriaBuilder) -> {
            List<Predicate> predicates = new ArrayList<>();

            if (idCliente != null) {
                predicates.add(criteriaBuilder.equal(
                        root.get("cliente").get("idCliente"), idCliente));
            }

            if (idEstatusVacante != null) {
                predicates.add(criteriaBuilder.equal(
                        root.get("estatusVacante").get("idEstatusVacante"), idEstatusVacante));
            }

            if (idTipoPosicion != null) {
                predicates.add(criteriaBuilder.equal(
                        root.get("tipoPosicion").get("idTipoPosicion"), idTipoPosicion));
            }

            if (idTipoVacante != null) {
                predicates.add(criteriaBuilder.equal(
                        root.get("tipoVacante").get("idTipoVacante"), idTipoVacante));
            }

            if (statusPublicada != null) {
                predicates.add(criteriaBuilder.equal(
                        root.get("statusPublicada"), statusPublicada));
            }

            if (idUsuarioResponsable != null) {
                predicates.add(criteriaBuilder.equal(
                        root.get("usuarioResponsable").get("idUsuario"), idUsuarioResponsable));
            }
            
            if (nombreCliente != null) {
            	predicates.add(criteriaBuilder.equal(
            			root.get("nombreCliente"), nombreCliente));
            }
            
            if (idEmpresaContratante != null) {
            	predicates.add(criteriaBuilder.equal(
            			root.get("idEmpresaContratante"), idEmpresaContratante));
            }

            if (searchTerm != null && !searchTerm.isBlank()) {
                String likePattern = "%" + searchTerm.toUpperCase() + "%";
                Predicate ticketMatch = criteriaBuilder.like(
                        criteriaBuilder.upper(root.get("ticket")), likePattern);
                Predicate nombreMatch = criteriaBuilder.like(
                        criteriaBuilder.upper(root.get("nombreVacante")), likePattern);
                predicates.add(criteriaBuilder.or(ticketMatch, nombreMatch));
            }

            return criteriaBuilder.and(predicates.toArray(new Predicate[0]));
        };
    }
}
