package com.practica.postman.repositories;

import com.practica.postman.models.OrdenItemEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrdenItemRepository extends JpaRepository<OrdenItemEntity, Long> {
}
