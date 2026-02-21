package com.mcllent.ats.vacante.infrastructure.adapter.out.persistence.entity;

import java.time.LocalDate;
import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate; // FALTABA ESTE IMPORT
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "ATS_VACANTE", schema = "db_app")
public class VacanteEntityMj {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_vacante")
    private Long id;

    // --- RELACIONES POR OBJETO (Soportan el Mapper Híbrido) ---

    @ManyToOne
    @JoinColumn(name = "id_cliente", nullable = false)
    private ClienteEntityMj cliente;

    @ManyToOne
    @JoinColumn(name = "id_tipo_posicion")
    private TipoPosicionEntity tipoPosicion;

    @ManyToOne
    @JoinColumn(name = "id_tipo_vacante")
    private TipoVacanteEntity tipoVacante;

    @ManyToOne
    @JoinColumn(name = "id_estatus_vacante", nullable = false)
    private EstatusVacanteEntity estatusVacante;

    @ManyToOne
    @JoinColumn(name = "id_usuario", nullable = false)
    private UsuarioEntity usuario;

    @ManyToOne
    @JoinColumn(name = "id_usuario_responsable")
    private UsuarioEntity usuarioResponsable;

    // --- CAMPOS DIRECTOS ---

    @Column(name = "nombre_vacante", length = 255)
    private String nombreVacante;

    @Column(name = "formacion", length = 500)
    private String formacion;

    @Column(name = "formacion_complementaria", length = 1000)
    private String formacionComplementaria;

    @Column(name = "edad_sugerida", length = 50)
    private String edadSugerida;

    @Column(name = "genero", length = 50)
    private String genero;

    @Column(name = "tiempo_experiencia", length = 255)
    private String tiempoExperiencia;

    @Column(name = "horario_trabajo", length = 255)
    private String horarioTrabajo;

    @Column(name = "modalidad_trabajo", length = 255)
    private String modalidadTrabajo;

    @Column(name = "lugar_trabajo", length = 255)
    private String lugarTrabajo;

    @Column(name = "duracion_contrato", length = 255)
    private String duracionContrato;

    @Column(name = "fecha_limite")
    private LocalDate fechaLimite;

    @Column(name = "reingreso", nullable = false)
    private Boolean reingreso;

    @Column(name = "nombre_area", length = 255)
    private String nombreArea;

    @Column(name = "nombre_proyecto", length = 255)
    private String nombreProyecto;

    @Column(name = "numero_posiciones", nullable = false)
    private Integer numeroPosiciones;

    @Column(name = "comentarios_adicionales", length = 2000)
    private String comentariosAdicionales;

    @Column(name = "status_publicada", nullable = false)
    private Boolean statusPublicada;

    @Column(name = "desc_requerimiento")
    private String descRequerimiento;

    @Column(name = "ticket", length = 1000)
    private String ticket;

    @Column(name = "nombre_cliente", length = 255)
    private String nombreCliente;

    // Se mantiene como ID simple según tu requerimiento
    @Column(name = "id_empresa_contratante")
    private Long idEmpresaContratante;

    @Column(name = "publicar_campo")
    private Boolean publicarCampo;

    @Column(name = "tipo_requerimiento")
    private Integer tipoRequerimiento;

    @Column(name = "desc_requerimiento_publicar")
    private String descRequerimientoPublicar;

    @Column(name = "tecnologias")
    private String tecnologias;

    @Column(name = "herramientas")
    private String herramientas;

    @Column(name = "certificaciones")
    private String certificaciones;

    @Column(name = "funciones")
    private String funciones;

    @Column(name = "tarifa", length = 100)
    private String tarifa;

    @Column(name = "esquema_contratacion", length = 100)
    private String esquemaContratacion;

    @Column(name = "perfil_solicitado", length = 100)
    private String perfilSolicitado;

    @Column(name = "fecha_creacion", nullable = false, updatable = false)
    private LocalDateTime fechaCreacion;

    @Column(name = "fecha_actualizacion")
    private LocalDateTime fechaActualizacion;
    
    @Column (name = "status", nullable = false)
    private Boolean status = true;

    @PrePersist
    void prePersist() {
        this.fechaCreacion = LocalDateTime.now();
    }

    @PreUpdate
    void preUpdate() {
        this.fechaActualizacion = LocalDateTime.now();
    }
}