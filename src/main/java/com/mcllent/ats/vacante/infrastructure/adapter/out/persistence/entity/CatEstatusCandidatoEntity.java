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
@Table(name = "CAT_ESTATUS_CANDIDATO", schema = "db_app")
public class CatEstatusCandidatoEntity {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id_estatus_candidato")
	private Integer idEstatusCandidato;

	@Column(name = "id_cliente", nullable = false)
	private Integer idCliente;

	@Column(name = "nombre", nullable = false, length = 255)
	private String nombre;

	@Column(name = "es_estado_final", nullable = false)
	private Boolean esEstadoFinal = false;

	@Column(name = "status", nullable = false)
	private Boolean status = true;

	@Column(name = "fecha_creacion", nullable = false, updatable = false)
	private LocalDateTime fechaCreacion;

	@Column(name = "fecha_actualizacion")
	private LocalDateTime fechaActualizacion;

	@PrePersist
	protected void onCreate() {
		this.fechaCreacion = LocalDateTime.now();
		if (this.esEstadoFinal == null) {
			this.esEstadoFinal = false;
		}
		if (this.status == null) {
			this.status = true;
		}
	}
}