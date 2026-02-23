package com.mcllent.ats.vacante.infrastructure.adapter.out.persistence.entity;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "SEG_USUARIO", schema = "db_app", uniqueConstraints = { @UniqueConstraint(columnNames = { "username" }) })
public class UsuarioEntity {

	@PrePersist
	void prePersist() {
		this.fechaCreacion = LocalDateTime.now();
	}

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id_usuario")
	private Long idUsuario;

	@Column(name = "id_cliente", nullable = false)
	private Integer idCliente;

	@Column(nullable = false, length = 100)
	private String username;

	@Column(nullable = false, length = 500)
	private String password;

	@Column(nullable = false)
	private String nombre;

	@Column(nullable = false)
	private String email;

	@Column(nullable = false)
	private Boolean status = true;

	@Column(name = "es_master", nullable = false)
	private Boolean esMaster = false;

	@Column(name = "fecha_creacion", nullable = false)
	private LocalDateTime fechaCreacion;

	@Column(name = "fecha_actualizacion")
	private LocalDateTime fechaActualizacion;

	@OneToMany(mappedBy = "usuario")
	private Set<VacanteEntity> vacantes = new HashSet<>();

	
}
