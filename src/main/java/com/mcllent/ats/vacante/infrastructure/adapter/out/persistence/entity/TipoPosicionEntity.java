package com.mcllent.ats.vacante.infrastructure.adapter.out.persistence.entity;

import java.time.LocalDateTime;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "CAT_TIPO_POSICION", schema = "db_app")
public class TipoPosicionEntity {
	@Id 
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	@Column(name="id_tipo_posicion")
	private Long idTipoPosicion;
	
	@ManyToOne
	@JoinColumn(name = "id_cliente", nullable = false)
	private ClienteEntity cliente;

	@Column(name = "nombre")
	private String nombre;

	@Column(name = "status")
	private Boolean status = Boolean.TRUE;

	@Column(name = "fecha_creacion")
	private LocalDateTime fechaCreacion;

	@Column(name = "fecha_actualizacion")
	private LocalDateTime fechaActualizacion;
}