package com.mcllent.ats.vacante.infrastructure.adapter.out.persistence.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "CAT_TIPO_POSICION", schema = "db_app", uniqueConstraints = {
    @UniqueConstraint(name = "uq_tipo_posicion_cliente", columnNames = {"id_cliente", "nombre"})
})
@Data
@NoArgsConstructor
@AllArgsConstructor
public class CatTipoPosicionEntity {

    @Id
    @Column(name = "id_tipo_posicion")
    private Integer idTipoPosicion;

    @Column(name = "id_cliente", nullable = false)
    private Integer idCliente;

    @Column(name = "nombre", length = 255, nullable = false)
    private String nombre;

    @Column(name = "status", nullable = false)
    private Boolean status = true;

    @Column(name = "fecha_creacion", nullable = false, updatable = false)
    private LocalDateTime fechaCreacion;

    @Column(name = "fecha_actualizacion")
    private LocalDateTime fechaActualizacion;
    
    @OneToMany(mappedBy = "tipoPosicion", cascade = CascadeType.ALL)
    private Set<VacanteEntity> vacantes = new HashSet<>();

    @PrePersist
    protected void onCreate() {
        this.fechaCreacion = LocalDateTime.now();
        if (this.status == null) {
            this.status = true;
        }
    }

    @PreUpdate
    protected void onUpdate() {
        this.fechaActualizacion = LocalDateTime.now();
    }
}