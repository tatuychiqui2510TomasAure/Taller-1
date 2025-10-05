package com.practica.postman.controllers;

import com.practica.postman.models.ProductoEntity;
import com.practica.postman.repositories.ProductoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/productos")
public class ProductoController {


    @Autowired
    private ProductoRepository productoRepository;

    // GET - Obtener todos los productos
    @GetMapping
    public ResponseEntity<List<ProductoEntity>> getAllProductos() {
        List<ProductoEntity> productos = productoRepository.findAll();
        return ResponseEntity.ok(productos);
    }

    // GET - Obtener producto por ID
    @GetMapping("/{id}")
    public ResponseEntity<ProductoEntity> getProductoById(@PathVariable Long id) {
        return productoRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}
