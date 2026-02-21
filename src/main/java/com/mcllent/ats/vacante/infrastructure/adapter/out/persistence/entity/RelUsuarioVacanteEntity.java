package com.mcllent.ats.vacante.infrastructure.adapter.out.persistence.entity;
 
import java.time.LocalDateTime;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
 
@Getter
@Setter
@Entity
@Table(name = "REL_USUARIO_VACANTE", schema = "db_app")
public class RelUsuarioVacanteEntity {
 
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_rel_usuario_vacante")
    private Integer idRelUsuarioVacante;
 
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_usuario", nullable = false)
    private UsuarioEntity usuario;
 
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_vacante", nullable = false)
    private VacanteEntity vacante;
 
    @Column(name = "status", nullable = false)
    private Boolean status = true;
 
    @Column(name = "fecha_asignacion", nullable = false)
    private LocalDateTime fechaAsignacion;
 
    @PrePersist
    protected void onCreate() {
        if (this.fechaAsignacion == null) {
            this.fechaAsignacion = LocalDateTime.now();
        }
    }
}