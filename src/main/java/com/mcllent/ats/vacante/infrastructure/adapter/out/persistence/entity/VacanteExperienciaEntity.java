package com.mcllent.ats.vacante.infrastructure.adapter.out.persistence.entity;

import java.time.LocalDateTime;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "ATS_VACANTE_EXPERIENCIA", schema = "db_app")
public class VacanteExperienciaEntity {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id_experiencia")
	private Long id;

	@Column(name = "id_vacante")
	private Long idVacante;

	@Column(name = "tipo")
	private String tipo;

	private String descripcion;

	private String status;

	@Column(name = "fecha_creacion")
	private LocalDateTime fechaCreacion;
}
