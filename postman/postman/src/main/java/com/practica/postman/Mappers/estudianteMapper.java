package com.practica.postman.Mappers;

import com.practica.postman.Request.EstudianteRequest;
import com.practica.postman.models.EstudianteEntity;
import org.mapstruct.Mapper;
import org.springframework.web.bind.annotation.RequestBody;


@Mapper(componentModel="spring")

public interface estudianteMapper {


    EstudianteEntity toEntity(EstudianteRequest request);


}
//sistema de gestion de ordenes y productos tabla producto, la entidad orden, y la entidad orden item