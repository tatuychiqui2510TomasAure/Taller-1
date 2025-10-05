package com.practica.postman.models;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name="estudiante")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

public class EstudianteEntity {

    @Id
    @Column(name="id_estudiante", nullable = false)
    private Long idEstudiante;

    @Column(name="nombre", nullable = false)
    private String nombre;

    @Column(name="apellido", nullable = false)
    private String apellido;

    @Column(name="documento", nullable = false)
    private Long documento;

    @Column(name="correo",nullable = false )
    private String correo;

    @Column(name="Telefono",nullable = true )
    private String telefono;

    @Column(name="Direccion",nullable = true )
    private String direccion;

    @Column(name="Genero",nullable = true )
    private String genero;


}
