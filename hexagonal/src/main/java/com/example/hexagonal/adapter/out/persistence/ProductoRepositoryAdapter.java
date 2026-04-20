package com.example.hexagonal.adapter.out.persistence;

import com.example.hexagonal.domain.model.Producto;
import com.example.hexagonal.domain.port.out.ProductoRepositoryPort;

import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Component
public class ProductoRepositoryAdapter implements ProductoRepositoryPort {

    private final ProductoJpaRepository repo;

    public ProductoRepositoryAdapter(ProductoJpaRepository repo) {
        this.repo = repo;
    }

    @Override
    public Producto guardar(Producto p) {
        ProductoJpaEntity entity = new ProductoJpaEntity(
                p.getId(),
                p.getNombre(),
                p.getDescripcion(),
                p.getPrecio(),
                p.getStock()
        );

        ProductoJpaEntity saved = repo.save(entity);

        return new Producto(
                saved.getId(),
                saved.getNombre(),
                saved.getDescripcion(),
                saved.getPrecio(),
                saved.getStock()
        );
    }

    @Override
    public Optional<Producto> buscarPorId(Long id) {
        return repo.findById(id)
                .map(e -> new Producto(
                        e.getId(),
                        e.getNombre(),
                        e.getDescripcion(),
                        e.getPrecio(),
                        e.getStock()
                ));
    }

    @Override
    public List<Producto> buscarTodos() {
        return repo.findAll().stream()
                .map(e -> new Producto(
                        e.getId(),
                        e.getNombre(),
                        e.getDescripcion(),
                        e.getPrecio(),
                        e.getStock()
                ))
                .collect(Collectors.toList());
    }

    @Override
    public void eliminar(Long id) {
        repo.deleteById(id);
    }
}