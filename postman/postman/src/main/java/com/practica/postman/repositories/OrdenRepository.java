package com.practica.postman.repositories;

import com.practica.postman.models.OrdenEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrdenRepository extends JpaRepository<OrdenEntity, Long> {
}
