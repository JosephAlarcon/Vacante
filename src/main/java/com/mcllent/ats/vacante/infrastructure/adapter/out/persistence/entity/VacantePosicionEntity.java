package com.mcllent.ats.vacante.infrastructure.adapter.out.persistence.entity;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;

@Getter
@Setter
@Entity
@Table(name = "ATS_VACANTE_POSICION", schema = "db_app")
public class VacantePosicionEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_posicion")
    private Integer idPosicion;

    @Column(name = "id_vacante", nullable = false)
    private Integer idVacante;

    @Column(name = "nombre_posicion", nullable = false, length = 255)
    private String nombrePosicion;

    @Column(name = "descripcion", length = 1000)
    private String descripcion;

    @Column(name = "status", nullable = false)
    private Boolean status = true;

    @Column(name = "fecha_creacion", nullable = false, updatable = false)
    private LocalDateTime fechaCreacion;

    @Column(name = "fecha_actualizacion")
    private LocalDateTime fechaActualizacion;

    @PrePersist
    protected void onCreate() {
        this.fechaCreacion = LocalDateTime.now();
        if (this.status == null) {
            this.status = true;
        }
    }
}