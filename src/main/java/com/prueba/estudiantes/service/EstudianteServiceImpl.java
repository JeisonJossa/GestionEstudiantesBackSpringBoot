package com.prueba.estudiantes.service.impl;

import com.prueba.estudiantes.dto.EstudianteDTO;
import com.prueba.estudiantes.entity.Estudiante;
import com.prueba.estudiantes.mapper.EstudianteMapper;
import com.prueba.estudiantes.repository.EstudianteRepository;
import com.prueba.estudiantes.service.EstudianteService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class EstudianteServiceImpl implements EstudianteService {

    private final EstudianteRepository estudianteRepository;
    private final EstudianteMapper estudianteMapper;

    @Override
    public EstudianteDTO agregarEstudiante(EstudianteDTO dto) {
        Estudiante estudiante = estudianteMapper.toEntity(dto);
        Estudiante guardado = estudianteRepository.save(estudiante);
        return estudianteMapper.toDTO(guardado);
    }

    @Override
    public List<EstudianteDTO> listarEstudiantes() {
        return estudianteRepository.findAll()
                .stream()
                .map(estudianteMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public void eliminarEstudiante(Long id) {
        estudianteRepository.deleteById(id);
    }

    @Override
    public EstudianteDTO editarEstudiante(Long id, EstudianteDTO dto) {
        Estudiante estudiante = estudianteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Estudiante no encontrado"));

        estudiante.setNombre(dto.getNombre());
        estudiante.setEmail(dto.getEmail());
        estudiante.setCarrera(dto.getCarrera());
        estudiante.setSemestre(dto.getSemestre());

        Estudiante actualizado = estudianteRepository.save(estudiante);
        return estudianteMapper.toDTO(actualizado);
    }

}
