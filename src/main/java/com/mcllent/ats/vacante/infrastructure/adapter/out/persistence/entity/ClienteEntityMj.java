package com.mcllent.ats.vacante.infrastructure.adapter.out.persistence.entity;


import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Getter
@Setter
@Entity
@Table(name = "CAT_CLIENTE", schema = "db_app")
public class ClienteEntityMj {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_cliente")
    private Long idCliente;

    @Column(name = "nombre_cliente", nullable = false, length = 255)
    private String nombreCliente;

    @Column(name = "descripcion", nullable = false, length = 255)
    private String descripcion;

    @Column(name = "ruta_logo", length = 300)
    private String rutaLogo;

    @Column(name = "status", nullable = false)
    private Boolean status = true;

    @Column(name = "usa_areas")
    private Boolean usaAreas = false;

    @Column(name = "fecha_creacion", nullable = false)
    private LocalDateTime fechaCreacion;

    @Column(name = "fecha_actualizacion")
    private LocalDateTime fechaActualizacion;
}
