package com.mcllent.ats.vacante.infrastructure.adapter.out.persistence.mapper;

import com.mcllent.ats.vacante.domain.model.Candidato;
import com.mcllent.ats.vacante.domain.model.EstatusCandidato;
import com.mcllent.ats.vacante.domain.model.PosicionCandidato;
import com.mcllent.ats.vacante.domain.model.VacanteEstatusCandidato;
import com.mcllent.ats.vacante.infrastructure.adapter.out.persistence.entity.CandidatoEntity;
import com.mcllent.ats.vacante.infrastructure.adapter.out.persistence.entity.CatEstatusCandidatoEntity;
import com.mcllent.ats.vacante.infrastructure.adapter.out.persistence.entity.PosicionCandidatoEntity;
import com.mcllent.ats.vacante.infrastructure.adapter.out.persistence.entity.VacanteEstatusCandidatoEntity;

public final class CandidatoMapper {

    private CandidatoMapper() {}

    public static Candidato toDomain(CandidatoEntity entity) {
        return new Candidato(
            entity.getIdCandidato(),
            entity.getIdCliente(),
            entity.getIdUsuarioCreo(),
            entity.getNombre(),
            entity.getApellidoPaterno(),
            entity.getApellidoMaterno(),
            entity.getEmail(),
            entity.getTelefono(),
            entity.getCvUrl(),
            entity.getStatus(),
            entity.getIdEstatusCandidato(),
            entity.getFechaCreacion(),
            entity.getFechaActualizacion()
        );
    }

    public static EstatusCandidato toDomain(CatEstatusCandidatoEntity entity) {
        return new EstatusCandidato(
            entity.getIdEstatusCandidato(),
            entity.getIdCliente(),
            entity.getNombre(),
            entity.getEsEstadoFinal(),
            entity.getStatus(),
            entity.getFechaCreacion(),
            entity.getFechaActualizacion()
        );
    }

    public static VacanteEstatusCandidato toDomain(VacanteEstatusCandidatoEntity entity, String email, String telefono, String cvUrl) {
        return new VacanteEstatusCandidato(
            entity.getIdVacanteCandidato(),
            entity.getIdVacante(),
            entity.getIdCandidato(),
            entity.getIdEstatusCandidato(),
            email,
            telefono,
            cvUrl,
            entity.getFechaUltimoEstatus(),
            entity.getStatus(),
            entity.getFechaCreacion(),
            entity.getFechaActualizacion()
        );
    }

    public static PosicionCandidato toDomain(PosicionCandidatoEntity entity) {
        return new PosicionCandidato(
            entity.getIdPosicionCandidato(),
            entity.getIdPosicion(),
            entity.getIdCandidato(),
            entity.getComentarios(),
            entity.getStatus(),
            entity.getFechaCreacion(),
            entity.getFechaActualizacion()
        );
    }


    public static CandidatoEntity toEntity(Candidato c) {
        CandidatoEntity e = new CandidatoEntity();
        e.setIdCandidato(c.idCandidato());
        e.setIdCliente(c.idCliente());
        e.setIdUsuarioCreo(c.idUsuarioCreo());
        e.setNombre(c.nombre());
        e.setApellidoPaterno(c.apellidoPaterno());
        e.setApellidoMaterno(c.apellidoMaterno());
        e.setEmail(c.email());
        e.setTelefono(c.telefono());
        e.setCvUrl(c.cvUrl());
        e.setStatus(c.status() != null ? c.status() : true);
        e.setIdEstatusCandidato(c.idEstatusCandidato());
        e.setFechaCreacion(c.fechaCreacion());
        e.setFechaActualizacion(c.fechaActualizacion());
        return e;
    }

    public static VacanteEstatusCandidatoEntity toEntity(VacanteEstatusCandidato v) {
        VacanteEstatusCandidatoEntity e = new VacanteEstatusCandidatoEntity();
        e.setIdVacanteCandidato(v.idVacanteCandidato());
        e.setIdVacante(v.idVacante());
        e.setIdCandidato(v.idCandidato());
        e.setIdEstatusCandidato(v.idEstatusCandidato());
        e.setFechaUltimoEstatus(v.fechaUltimoEstatus());
        e.setStatus(v.status() != null ? v.status() : true);
        e.setFechaCreacion(v.fechaCreacion());
        e.setFechaActualizacion(v.fechaActualizacion());
        return e;
    }

    public static PosicionCandidatoEntity toEntity(PosicionCandidato p) {
        PosicionCandidatoEntity e = new PosicionCandidatoEntity();
        e.setIdPosicionCandidato(p.idPosicionCandidato());
        e.setIdPosicion(p.idPosicion());
        e.setIdCandidato(p.idCandidato());
        e.setComentarios(p.comentarios());
        e.setStatus(p.status() != null ? p.status() : true);
        e.setFechaCreacion(p.fechaCreacion());
        e.setFechaActualizacion(p.fechaActualizacion());
        return e;
    }
}