package com.practica.postman.Request;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class OrdenItemRequest {

    private Long productoId;  // ID del producto a ordenar
    private int cantidad;     // Cantidad solicitada
}
