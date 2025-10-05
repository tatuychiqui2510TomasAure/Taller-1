package com.practica.postman.models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name="Orden")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

public class OrdenEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="ordenId", nullable = false)
    private Long idOrden;

    @Column(nullable = false)
    private LocalDate fecha;

    @Column(nullable = false)
    private int total;

// relacion orden item
    @OneToMany(mappedBy = "orden", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<OrdenItemEntity> items;

}
