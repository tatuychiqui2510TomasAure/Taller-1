package com.practica.postman.Response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

public class OrdenResponse {
    private Long idOrden;                  // ID de la orden
    private LocalDate fecha;               // Fecha de la orden
    private int total;                     // Total
    private List<OrdenItemResponse> items; // Items con detalles
}
