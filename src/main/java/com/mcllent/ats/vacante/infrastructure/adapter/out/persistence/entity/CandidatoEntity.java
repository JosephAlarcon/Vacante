package com.mcllent.ats.vacante.infrastructure.adapter.out.persistence.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
@Entity
@Table(name = "ATS_CANDIDATO", schema = "db_app")
public class CandidatoEntity {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id_candidato")
	private Integer idCandidato;

	@Column(name = "id_cliente", nullable = false)
	private Integer idCliente;

	@Column(name = "id_usuario_creo", nullable = false)
	private Integer idUsuarioCreo;

	@Column(name = "nombre", nullable = false, length = 255)
	private String nombre;

	@Column(name = "apellido_paterno", length = 255)
	private String apellidoPaterno;

	@Column(name = "apellido_materno", length = 255)
	private String apellidoMaterno;

	@Column(name = "email", length = 255)
	private String email;

	@Column(name = "telefono", length = 50)
	private String telefono;

	@Column(name = "cv_url", length = 500)
	private String cvUrl;

	@Column(name = "status", nullable = false)
	private Boolean status = true;

	@Column(name = "id_estatus_candidato")
	private Integer idEstatusCandidato;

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