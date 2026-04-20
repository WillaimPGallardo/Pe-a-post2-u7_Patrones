package com.example.hexagonal.domain.service;

import com.example.hexagonal.domain.model.Producto;
import com.example.hexagonal.domain.port.in.*;
import com.example.hexagonal.domain.port.out.ProductoRepositoryPort;

import java.util.List;

public class ProductoDomainService implements
        CrearProductoUseCase,
        ListarProductosUseCase,
        ActualizarStockUseCase {

    private final ProductoRepositoryPort repo;

    public ProductoDomainService(ProductoRepositoryPort repo) {
        this.repo = repo;
    }

    @Override
    public Producto crear(Producto producto) {
        return repo.guardar(producto);
    }

    @Override
    public List<Producto> listarTodos() {
        return repo.buscarTodos();
    }

    @Override
    public Producto buscarPorId(Long id) {
        return repo.buscarPorId(id)
                .orElseThrow(() -> new RuntimeException("Producto no encontrado"));
    }

    @Override
    public Producto reducirStock(Long id, int cantidad) {
        Producto p = buscarPorId(id);
        p.reducirStock(cantidad);
        return repo.guardar(p);
    }
}