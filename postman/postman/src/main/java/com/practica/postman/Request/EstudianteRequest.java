package com.practica.postman.Request;

import jakarta.persistence.Column;
import jakarta.persistence.Id;
import lombok.Data;

@Data

public class EstudianteRequest {

    private Long idEstudiante;
    private String nombre;
    private String apellido;
    private Long documento;
    private String correo;
    private String telefono;
    private String direccion;
    private String genero;

}
