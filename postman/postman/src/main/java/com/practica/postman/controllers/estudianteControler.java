package com.practica.postman.controllers;

import com.practica.postman.Request.EstudianteRequest;
import com.practica.postman.models.EstudianteEntity;
import com.practica.postman.services.estudianteServiceInterface;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/estudiantes")
@AllArgsConstructor


public class estudianteControler {

    private final estudianteServiceInterface service;

    @GetMapping ("/todosEstudiantes")
    public List<EstudianteEntity> obtenerTodos(){
        List<EstudianteEntity> estudiantes = service.getEstudiante();
        return estudiantes;
    }


    @GetMapping ("/estudiante/{id}")
    public ResponseEntity<EstudianteEntity> obtenerPorId(@PathVariable Long id){
        EstudianteEntity estudiante = service.getEstudiantePorId(id);
        if(estudiante==null){
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(estudiante);
    }

    @PostMapping("/crearEstudiante")
    public ResponseEntity<EstudianteEntity> crearEstudiante(@RequestBody EstudianteRequest request) {
        EstudianteEntity nuevoEstudiante = service.guardarEstudiante(request);
        return new ResponseEntity<>(nuevoEstudiante, HttpStatus.CREATED);
    }

    @PutMapping("/actualizarEstudiante/{id}") // 👈 Sugiero usar /estudiante para consistencia
    public ResponseEntity<EstudianteEntity> actualizarEstudiante(
            @PathVariable long id, // ID del estudiante a actualizar
            @RequestBody EstudianteEntity estudianteActualizado // Nuevos datos del estudiante
    ) {
        // Lógica para actualizar (debe estar en el Service)
        EstudianteEntity estudiante = service.actualizarEstudiante(id, estudianteActualizado);

        // Manejo de errores (si el estudiante no existe)
        if (estudiante == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(estudiante);
    }


    @DeleteMapping ("/eliminarEstudiante/{id}")
    public ResponseEntity<Void> borrarEstudiante(@PathVariable long id){

        // Llamamos al servicio que nos dirá si la eliminación fue exitosa (true/false)
        boolean eliminado = service.eliminarEstudiante(id);

        if (eliminado) {
            // ✅ Éxito: 204 No Content (el estándar para eliminaciones exitosas sin cuerpo de respuesta)
            return ResponseEntity.noContent().build();
        } else {
            // ✅ Falla: 404 Not Found (el estudiante no existía para ser eliminado)
            return ResponseEntity.notFound().build();
        }
    }
}
