package com.prueba.estudiantes.service;

import com.prueba.estudiantes.dto.EstudianteDTO;

import java.util.List;

public interface EstudianteService {

    EstudianteDTO agregarEstudiante(EstudianteDTO estudianteDTO);

    List<EstudianteDTO> listarEstudiantes();

    void eliminarEstudiante(Long id);

    EstudianteDTO editarEstudiante(Long id, EstudianteDTO estudianteDTO);

}
