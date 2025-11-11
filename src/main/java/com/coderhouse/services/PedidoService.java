package com.coderhouse.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.coderhouse.interfaces.CRUDInterface;
import com.coderhouse.models.Pedido;
import com.coderhouse.models.Producto;
import com.coderhouse.repositories.PedidoRepository;
import com.coderhouse.repositories.ProductoRepository;

import jakarta.transaction.Transactional;

@Service
public class PedidoService implements CRUDInterface<Pedido, Long> {

	private final String messagePedido = "Pedido no encontrado";
	private final String messageProducto = "Producto no encontrado";
	
	@Autowired
	private PedidoRepository repo;
	@Autowired
	private ProductoRepository repoProduct;
	
	@Override
	public List<Pedido> findAll() {
		return repo.findAll();
	}

	@Override
	public Pedido findById(Long id) {
		return repo.findById(id)
				.orElseThrow(() -> new IllegalArgumentException(messagePedido));
	}

	@Override
	@Transactional
	public Pedido save(Pedido pedidoNuevo) {
		return repo.save(pedidoNuevo);
	}

	@Override
	@Transactional
	public Pedido update(Long id, Pedido pedidoActualizado) {
		Pedido pedido = findById(id);
		
		if(pedidoActualizado.getFecha() != null) {
			pedido.setFecha(pedidoActualizado.getFecha());
		}
		
		return repo.save(pedido);
	}

	@Override
	public void deleteById(Long id) {
		if(!repo.existsById(id)) {
			throw new IllegalArgumentException(messagePedido);
		}
		repo.deleteById(id);
	}
	
	@Transactional
	public Pedido asignarProductoPedido(Long pedidoId, Long productoId) {
		
		Pedido pedido = repo.findById(pedidoId)
				.orElseThrow(() -> new IllegalArgumentException(messagePedido));
		
		Producto producto = repoProduct.findById(productoId)
				.orElseThrow(() -> new IllegalArgumentException(messageProducto));
		
		if(pedido.getProductos().contains(producto)) {
			throw new IllegalStateException("El producto ya esta asignado a este pedido");
		}
		
		pedido.getProductos().add(producto);
		
		return repo.save(pedido);
	}
}
