package com.example.hexagonal.adapter.in.web;

import com.example.hexagonal.domain.model.Producto;
import com.example.hexagonal.domain.port.in.*;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/productos")
public class ProductoController {

    private final CrearProductoUseCase crear;
    private final ListarProductosUseCase listar;
    private final ActualizarStockUseCase stock;

    public ProductoController(CrearProductoUseCase crear,
                              ListarProductosUseCase listar,
                              ActualizarStockUseCase stock) {
        this.crear = crear;
        this.listar = listar;
        this.stock = stock;
    }

    @GetMapping
    public List<Producto> listar() {
        return listar.listarTodos();
    }

    @PostMapping
    public Producto crear(@RequestBody Producto p) {
        return crear.crear(p);
    }
}