package com.practica.postman.services;

import com.practica.postman.Request.OrdenRequest;
import com.practica.postman.Response.OrdenResponse;

import java.util.List;

public interface OrdenServiceInterface {
    OrdenResponse createOrden(OrdenRequest request);

    List<OrdenResponse> getAllOrdenes();

    OrdenResponse getOrdenById(Long id);

    OrdenResponse updateOrden(Long id, OrdenRequest request);

    void deleteOrden(Long id);
}
