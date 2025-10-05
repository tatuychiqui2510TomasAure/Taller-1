package com.practica.postman.repositories;

import com.practica.postman.models.EstudianteEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface estudianteRepositories extends JpaRepository<EstudianteEntity,Long> {
}
