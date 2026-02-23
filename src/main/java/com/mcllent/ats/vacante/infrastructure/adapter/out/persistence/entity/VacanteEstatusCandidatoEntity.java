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
@Table(name = "ATS_VACANTE_ESTATUS_CANDIDATO", schema = "db_app")
public class VacanteEstatusCandidatoEntity {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id_vacante_candidato")
	private Integer idVacanteCandidato;

	@Column(name = "id_vacante", nullable = false)
	private Integer idVacante;

	@Column(name = "id_candidato", nullable = false)
	private Integer idCandidato;

	@Column(name = "id_estatus_candidato", nullable = false)
	private Integer idEstatusCandidato;

	@Column(name = "fecha_ultimo_estatus")
	private LocalDateTime fechaUltimoEstatus;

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