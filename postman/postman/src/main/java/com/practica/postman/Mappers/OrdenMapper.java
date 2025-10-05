package com.practica.postman.Mappers;

import com.practica.postman.Request.OrdenRequest;
import com.practica.postman.Response.OrdenItemResponse;
import com.practica.postman.Response.OrdenResponse;
import com.practica.postman.models.OrdenEntity;
import org.springframework.stereotype.Component;

import java.util.stream.Collectors;

@Component
public class OrdenMapper {
    public OrdenEntity toEntity(OrdenRequest request) {
        if (request == null) return null;

        OrdenEntity orden = new OrdenEntity();
        orden.setFecha(request.getFecha());
        orden.setTotal(request.getTotal());
        return orden;
    }

    public OrdenResponse toResponse(OrdenEntity entity) {
        if (entity == null) return null;

        OrdenResponse response = new OrdenResponse();
        response.setIdOrden(entity.getIdOrden());
        response.setFecha(entity.getFecha());
        response.setTotal(entity.getTotal());

        if (entity.getItems() != null) {
            response.setItems(
                    entity.getItems().stream()
                            .map(item -> {
                                OrdenItemResponse itemResp = new OrdenItemResponse();
                                itemResp.setIdOrdenItem(item.getIdOrdenItem());
                                itemResp.setCantidad(item.getCantidad());
                                if (item.getIdProducto() != null) {
                                    itemResp.setProductoId(item.getIdProducto().getIdProducto());
                                    itemResp.setProductoNombre(item.getIdProducto().getNombre());
                                }
                                return itemResp;
                            })
                            .collect(Collectors.toList())
            );
        }
        return response;
    }

    public void updateEntity(OrdenRequest request, OrdenEntity entity) {
        if (request == null || entity == null) return;
        entity.setFecha(request.getFecha());
        entity.setTotal(request.getTotal());
    }
}
