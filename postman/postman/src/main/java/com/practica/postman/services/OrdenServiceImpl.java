package com.practica.postman.services;


import com.practica.postman.Mappers.OrdenItemMapper;
import com.practica.postman.Mappers.OrdenMapper;
import com.practica.postman.Request.OrdenItemRequest;
import com.practica.postman.Request.OrdenRequest;
import com.practica.postman.Response.OrdenResponse;
import com.practica.postman.models.OrdenEntity;
import com.practica.postman.models.OrdenItemEntity;
import com.practica.postman.models.ProductoEntity;
import com.practica.postman.repositories.OrdenRepository;
import com.practica.postman.repositories.ProductoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class OrdenServiceImpl implements OrdenServiceInterface{

    @Autowired
    private OrdenRepository ordenRepository;

    @Autowired
    private ProductoRepository productoRepository;

    @Autowired
    private OrdenMapper ordenMapper;

    @Autowired
    private OrdenItemMapper ordenItemMapper;

    @Override
    @Transactional
    public OrdenResponse createOrden(OrdenRequest request) {
        OrdenEntity orden = ordenMapper.toEntity(request);
        List<OrdenItemEntity> items = new ArrayList<>();

        for (OrdenItemRequest itemRequest : request.getItems()) {
            ProductoEntity producto = productoRepository.findById(itemRequest.getProductoId())
                    .orElseThrow(() -> new RuntimeException("Producto no encontrado: " + itemRequest.getProductoId()));

            if (producto.getStock() < itemRequest.getCantidad()) {
                throw new RuntimeException("Stock insuficiente para producto: " + producto.getNombre()
                        + ". Stock disponible: " + producto.getStock());
            }

            OrdenItemEntity item = ordenItemMapper.toEntity(itemRequest, producto, orden);
            items.add(item);

            producto.setStock(producto.getStock() - itemRequest.getCantidad());
            productoRepository.save(producto);
        }

        orden.setItems(items);
        OrdenEntity savedOrden = ordenRepository.save(orden);
        return ordenMapper.toResponse(savedOrden);
    }

    @Override
    public List<OrdenResponse> getAllOrdenes() {
        return ordenRepository.findAll().stream()
                .map(ordenMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public OrdenResponse getOrdenById(Long id) {
        OrdenEntity orden = ordenRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Orden no encontrada: " + id));
        return ordenMapper.toResponse(orden);
    }

    @Override
    @Transactional
    public OrdenResponse updateOrden(Long id, OrdenRequest request) {
        OrdenEntity ordenExistente = ordenRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Orden no encontrada: " + id));

        for (OrdenItemEntity itemAntiguo : ordenExistente.getItems()) {
            ProductoEntity producto = itemAntiguo.getIdProducto();
            producto.setStock(producto.getStock() + itemAntiguo.getCantidad());
            productoRepository.save(producto);
        }

        ordenExistente.getItems().clear();
        ordenMapper.updateEntity(request, ordenExistente);

        for (OrdenItemRequest itemRequest : request.getItems()) {
            ProductoEntity producto = productoRepository.findById(itemRequest.getProductoId())
                    .orElseThrow(() -> new RuntimeException("Producto no encontrado: " + itemRequest.getProductoId()));

            if (producto.getStock() < itemRequest.getCantidad()) {
                throw new RuntimeException("Stock insuficiente para producto: " + producto.getNombre()
                        + ". Stock disponible: " + producto.getStock());
            }

            OrdenItemEntity item = ordenItemMapper.toEntity(itemRequest, producto, ordenExistente);
            ordenExistente.getItems().add(item);

            producto.setStock(producto.getStock() - itemRequest.getCantidad());
            productoRepository.save(producto);
        }

        OrdenEntity updatedOrden = ordenRepository.save(ordenExistente);
        return ordenMapper.toResponse(updatedOrden);
    }

    @Override
    @Transactional
    public void deleteOrden(Long id) {
        OrdenEntity orden = ordenRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Orden no encontrada: " + id));

        for (OrdenItemEntity item : orden.getItems()) {
            ProductoEntity producto = item.getIdProducto();
            producto.setStock(producto.getStock() + item.getCantidad());
            productoRepository.save(producto);
        }

        ordenRepository.deleteById(id);
    }
}
