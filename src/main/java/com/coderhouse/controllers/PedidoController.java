package com.coderhouse.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.coderhouse.dto.AgregarPedidoProductoDTO;
import com.coderhouse.models.Pedido;
import com.coderhouse.responses.ErrorResponse;
import com.coderhouse.services.PedidoService;

@RestController
@RequestMapping("/api/pedidos")
public class PedidoController {

	@Autowired
	private PedidoService svc;
	
	@GetMapping
	public ResponseEntity<List<Pedido>> getAllPedidos(){
		try {
			List<Pedido> pedidos = svc.findAll();
			return ResponseEntity.ok(pedidos);
		} catch (Exception e) {
			return ResponseEntity.internalServerError().build();
		}
	}
	
	@GetMapping("/{pedidoId}")
	public ResponseEntity<Pedido> getPedidoById(@PathVariable Long pedidoId){
		try {
			Pedido pedido = svc.findById(pedidoId);
			return ResponseEntity.ok(pedido);
		} catch (IllegalArgumentException e) {
			return ResponseEntity.notFound().build();
		} catch (Exception e) {
			return ResponseEntity.internalServerError().build();
		}
	}
	
	@PostMapping("/create")
	public ResponseEntity<?> createPedido(@RequestBody Pedido pedido){
		try {
			Pedido pedidoCreado = svc.save(pedido);
			return ResponseEntity.status(HttpStatus.CREATED).body(pedidoCreado);
		} catch (IllegalStateException e) {
			ErrorResponse error = new ErrorResponse("Conflicto", e.getMessage());
			return ResponseEntity.status(HttpStatus.CONFLICT).body(error);
		} catch (Exception e) {
			return ResponseEntity.internalServerError().build();
		}
	}
	
	@PutMapping("/{pedidoId}")
	public ResponseEntity<Pedido> updatePedidoById(@PathVariable Long pedidoId, @RequestBody Pedido pedidoActualizado){
		try {
			Pedido pedido = svc.update(pedidoId, pedidoActualizado);
			return ResponseEntity.ok(pedido);
		} catch (IllegalArgumentException e) {
			return ResponseEntity.notFound().build();
		} catch (Exception e) {
			return ResponseEntity.internalServerError().build();
		}
	}
	
	@DeleteMapping("/{pedidoId}")
	public ResponseEntity<Void> deleteAlumnoById(@PathVariable Long pedidoId){
		try {
			svc.deleteById(pedidoId);
			return ResponseEntity.noContent().build();
		} catch (IllegalArgumentException e) {
			return ResponseEntity.notFound().build();
		} catch (Exception e) {
			return ResponseEntity.internalServerError().build();
		}
	}
	
	@PutMapping("/asignar-producto")
	public ResponseEntity<?> asignarProductoPedido(@RequestBody AgregarPedidoProductoDTO dto){
		try {
			Pedido pedidoActualizado = svc.asignarProductoPedido(dto.getPedidoId(), dto.getProductoId());
			return ResponseEntity.ok(pedidoActualizado);
		} catch (IllegalStateException e) {
			ErrorResponse error = new ErrorResponse("Conflicto", e.getMessage());
			return ResponseEntity.status(HttpStatus.CONFLICT).body(error);
		} catch (IllegalArgumentException e) {
			ErrorResponse error = new ErrorResponse("Error 404", e.getMessage());
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
		} catch (Exception e) {
			return ResponseEntity.internalServerError().build();
		}
	}
}
