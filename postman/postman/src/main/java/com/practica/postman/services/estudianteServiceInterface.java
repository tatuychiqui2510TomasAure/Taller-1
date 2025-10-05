package com.practica.postman.services;

import com.practica.postman.Request.EstudianteRequest;
import com.practica.postman.models.EstudianteEntity;

import java.util.List;


public interface estudianteServiceInterface {

    //Todos los estudiantes
    List<EstudianteEntity> getEstudiante();

    //estudiante por id
    EstudianteEntity getEstudiantePorId(long Id);

    //agregar estudiante
    EstudianteEntity guardarEstudiante(EstudianteRequest request);

    //actualizar estudiante
    EstudianteEntity actualizarEstudiante(long id, EstudianteEntity estudianteActualizado);


    //eliminar estudiante
    boolean eliminarEstudiante(long id);

}
