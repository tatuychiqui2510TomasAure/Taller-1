package com.practica.postman.models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;



@Entity
@Table(name="Producto")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

public class ProductoEntity {

    @Id
    @Column(name="producto_id", nullable = false)
    private Long idProducto;

    @Column(nullable = false)
    private String nombre;

    @Column(nullable = false)
    private int stock;

    @Column(name = "valor")
    private int precio;


}
