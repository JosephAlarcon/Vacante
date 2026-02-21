package com.mcllent.ats.vacante.infrastructure.adapter.out.persistence.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "ATS_VACANTE_SELECCION_CONTRATACION", schema = "db_app")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class VacanteSeleccionContratacionEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_seleccion")
    private Integer idSeleccion;

    @Column(name = "numero_entrevistas")
    private Integer numeroEntrevistas;

    @Column(name = "modalidad", length = 50)
    private String modalidad;

    @Column(name = "examen_prueba_tecnica", length = 100)
    private String examenPruebaTecnica;

    @Column(name = "limite_cobertura", length = 100)
    private String limiteCobertura;

    @Column(name = "caracteristicas_equipo_trabajo", length = 500)
    private String caracteristicasEquipoTrabajo;

    @Column(name = "status", nullable = false)
    private Boolean status = true;

    @Column(name = "fecha_creacion", nullable = false, updatable = false)
    private LocalDateTime fechaCreacion;

    @Column(name = "publicar_campo", nullable = false)
    private Boolean publicarCampo = true;

    @OneToOne
    @JoinColumn(name = "id_vacante", nullable = false)
    private VacanteEntity vacante;

    @PrePersist
    protected void onCreate() {
        this.fechaCreacion = LocalDateTime.now();
        if (this.status == null) this.status = true;
        if (this.publicarCampo == null) this.publicarCampo = true;
    }
}