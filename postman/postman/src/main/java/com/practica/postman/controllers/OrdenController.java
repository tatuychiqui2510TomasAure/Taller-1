package com.practica.postman.controllers;



import com.practica.postman.Request.OrdenRequest;
import com.practica.postman.Response.OrdenResponse;
import com.practica.postman.services.OrdenServiceInterface;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/ordenes")
public class OrdenController {

    @Autowired
    private OrdenServiceInterface ordenService;

    // CREATE - Crear nueva orden
    @PostMapping
    public ResponseEntity<OrdenResponse> createOrden(@RequestBody OrdenRequest request) {
        try {
            OrdenResponse response = ordenService.createOrden(request);
            return ResponseEntity.status(HttpStatus.CREATED).body(response);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
    }

    // READ ALL - Obtener todas las órdenes
    @GetMapping
    public ResponseEntity<List<OrdenResponse>> getAllOrdenes() {
        List<OrdenResponse> ordenes = ordenService.getAllOrdenes();
        return ResponseEntity.ok(ordenes);
    }

    // READ BY ID - Obtener orden por ID
    @GetMapping("/{id}")
    public ResponseEntity<OrdenResponse> getOrdenById(@PathVariable Long id) {
        try {
            OrdenResponse response = ordenService.getOrdenById(id);
            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    // UPDATE - Actualizar orden existente
    @PutMapping("/{id}")
    public ResponseEntity<OrdenResponse> updateOrden(
            @PathVariable Long id,
            @RequestBody OrdenRequest request) {
        try {
            OrdenResponse response = ordenService.updateOrden(id, request);
            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
    }

    // DELETE - Eliminar orden
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteOrden(@PathVariable Long id) {
        try {
            ordenService.deleteOrden(id);
            return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }
}
