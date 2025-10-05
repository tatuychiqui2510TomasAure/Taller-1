package com.practica.postman.Mappers;


import com.practica.postman.Request.OrdenItemRequest;
import com.practica.postman.models.OrdenEntity;
import com.practica.postman.models.OrdenItemEntity;
import com.practica.postman.models.ProductoEntity;
import org.springframework.stereotype.Component;

@Component
public class OrdenItemMapper {

    public OrdenItemEntity toEntity(OrdenItemRequest request, ProductoEntity producto, OrdenEntity orden) {
        if (request == null) return null;

        OrdenItemEntity item = new OrdenItemEntity();
        item.setCantidad(request.getCantidad());
        item.setIdProducto(producto);
        item.setOrden(orden);
        return item;
    }
}
