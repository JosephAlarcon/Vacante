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
@Table(name = "ATS_POSICION_CANDIDATO", schema = "db_app")
public class PosicionCandidatoEntity {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id_posicion_candidato")
	private Integer idPosicionCandidato;

	@Column(name = "id_posicion", nullable = false)
	private Integer idPosicion;

	@Column(name = "id_candidato")
	private Integer idCandidato;

	@Column(name = "comentarios", length = 2000)
	private String comentarios;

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