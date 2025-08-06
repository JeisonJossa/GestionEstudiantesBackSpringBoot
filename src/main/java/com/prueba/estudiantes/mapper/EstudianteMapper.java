package com.prueba.estudiantes.mapper;

import com.prueba.estudiantes.dto.EstudianteDTO;
import com.prueba.estudiantes.entity.Estudiante;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface EstudianteMapper {

    EstudianteDTO toDTO(Estudiante estudiante);

    Estudiante toEntity(EstudianteDTO dto);
}
