package com.mcllent.ats.vacante.infrastructure.adapter.out.persistence.entity;

import java.time.LocalDate;
import java.time.LocalDateTime;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;


@Setter
@Getter
@Entity
@Table(name = "ATS_VACANTE", schema = "db_app")
public class VacanteEntity {
	
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_vacante")
    private Long idVacante;

    @Column(name = "nombre_vacante", length = 255)
    private String nombreVacante;

    @Column(name = "formacion", length = 500)
    private String formacion;

    @Column(name = "formacion_complementaria", length = 1000)
    private String formacionComplementaria;

    @Column(name = "edad_sugerida")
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
    private Boolean reingreso = false;

    @Column(name = "nombre_area", length = 255)
    private String nombreArea;

    @Column(name = "nombre_proyecto", length = 255)
    private String nombreProyecto;

    @Column(name = "numero_posiciones", nullable = false)
    private Integer numeroPosiciones = 1;

    @Column(name = "comentarios_adicionales", length = 2000)
    private String comentariosAdicionales;

    @Column(name = "id_usuario_responsable")
    private Integer idUsuarioResponsable;

    @Column(name = "status_publicada")
    private Boolean statusPublicada;

    @Column(name = "desc_requerimiento", length = 5000)
    private String descRequerimiento;

    @Column(name = "fecha_creacion", nullable = false, updatable = false)
    private LocalDateTime fechaCreacion;

    @Column(name = "fecha_actualizacion")
    private LocalDateTime fechaActualizacion;

    @Column(name = "ticket", length = 1000, nullable = false)
    private String ticket;

    @Column(name = "nombre_cliente", length = 255, nullable = false)
    private String nombreCliente;

    @Column(name = "id_empresa_contratante", length = 255, nullable = false)
    private Integer idEmpresaContratante;

    @Column(name = "publicar_campo", nullable = false)
    private Boolean publicarCampo = true;

    @Column(name = "tipo_requerimiento", nullable = false)
    private Integer tipoRequerimiento;

    @Column(name = "desc_requerimiento_publicar", length = 5000)
    private String descRequerimientoPublicar;
    
    @Column(name = "tecnologias", length = 3000)
    private String tecnologias;
    
    @Column(name = "herramientas", length = 3000)
    private String herramientas;
    
    @Column(name = "certificaciones", length = 3000)
    private String certificaciones;
    
    @Column(name = "funciones", length = 3000)
    private String funciones;
    
    @Column(name = "tarifa", length = 100)
    private String tarifa;
    
    @Column(name = "esquema_contratacion", length = 100)
    private String esquemaCotizacion;

    @Column(name = "perfil_solicitado", length = 100)
    private String perfilSolicitado;
    
    @ManyToOne
    @JoinColumn(name = "id_cliente")
    private ClienteEntity cliente;
    
    @ManyToOne
    @JoinColumn(name = "id_usuario")
    private UsuarioEntity usuario;
    
    @ManyToOne
    @JoinColumn(name = "id_tipo_posicion")
    private CatTipoPosicionEntity tipoPosicion;
    
    @ManyToOne
    @JoinColumn(name = "id_tipo_vacante")
    private CatTipoVacanteEntity tipoVacante;

    @ManyToOne
    @JoinColumn(name = "id_estatus_vacante")
    private CatEstatusVacanteEntity estatusVacante;

    @OneToOne(mappedBy = "vacante", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private VacanteSeleccionContratacionEntity seleccion;
    
    @Column (name = "status", nullable = false)
    private Boolean status = true;
    
    @PrePersist
    protected void onCreate() {
        this.fechaCreacion = LocalDateTime.now();
        if (this.status == null) {
            this.status = true;
        }
    }
}
