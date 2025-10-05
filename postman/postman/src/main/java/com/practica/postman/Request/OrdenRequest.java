package com.practica.postman.Request;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class OrdenRequest {

    private LocalDate fecha;              // Fecha de la orden
    private int total;                    // Total de la orden
    private List<OrdenItemRequest> items; // Lista de productos
}
