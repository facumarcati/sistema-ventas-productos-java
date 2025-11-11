package com.coderhouse.models;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
@Entity
@Table(name = "Productos")
public class Producto {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@Column(name = "Codigo", nullable = false, unique = true)
	private String codigo; 
	
	@Column(name = "Nombre", nullable = false)
	private String nombre;
	
	@Column(name = "Precio", nullable = false)
	private Double precio;
	
	@Column(name = "Descripcion")
	private String descripcion;
	
	private LocalDateTime createdAt;
	
	@ManyToMany(mappedBy = "productos", fetch = FetchType.EAGER)
	private List<Pedido> pedidos = new ArrayList<>();
	
	@ManyToOne(fetch = FetchType.EAGER)
	private Categoria categoria;
}
