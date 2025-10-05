package com.practica.postman.Response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

public class OrdenItemResponse {

    private Long idOrdenItem;      // ID del item
    private Long productoId;       // ID del producto
    private String productoNombre; // Nombre del producto (para UX)
    private int cantidad;          // Cantidad ordenada
}
