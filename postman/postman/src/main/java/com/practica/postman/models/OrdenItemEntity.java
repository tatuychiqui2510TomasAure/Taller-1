package com.practica.postman.models;

import jakarta.persistence.*;
import lombok.*;




@Entity
@Table(name="Orden_Item")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor



public class OrdenItemEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="id_orden_item", nullable = false)
    private Long idOrdenItem;


    @Column(nullable = false)
    private int cantidad;

    @ManyToOne
    @JoinColumn(name="producto_id",nullable = false)
    private ProductoEntity IdProducto;

    @ManyToOne
    @JoinColumn(name="orden_id", nullable = false)
    private OrdenEntity orden;

}
