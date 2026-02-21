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
@Table(name = "ATS_VACANTE_FUNCION", schema = "db_app")
public class VacanteFuncionEntity {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id_funcion")
	private Long id;

	@Column(name = "id_vacante")
	private Long idVacante;

	private String descripcion;
	private String status;

	@Column(name = "fecha_creacion")
	private LocalDateTime fechaCreacion;
}
