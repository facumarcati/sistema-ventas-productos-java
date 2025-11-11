package com.coderhouse.models;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "Pedidos")
public class Pedido {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@Column(name = "Fecha")
	private LocalDateTime fecha;
	
	@ManyToMany(fetch = FetchType.EAGER)
	@JoinTable(name = "pedido_producto",
		joinColumns = @JoinColumn(name = "pedido_id"), 
		inverseJoinColumns = @JoinColumn(name = "producto_id"))
	@JsonIgnore
	private List<Producto> productos = new ArrayList<>();
}
