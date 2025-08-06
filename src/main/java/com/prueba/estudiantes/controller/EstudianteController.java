package com.prueba.estudiantes.controller;

import com.prueba.estudiantes.dto.EstudianteDTO;
import com.prueba.estudiantes.dto.ResponseDTO;
import com.prueba.estudiantes.service.EstudianteService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/estudiantes")
@RequiredArgsConstructor
public class EstudianteController {

    private final EstudianteService estudianteService;

    // Crear estudiante
    @PostMapping
    public ResponseEntity<ResponseDTO<EstudianteDTO>> crear(@RequestBody EstudianteDTO dto) {
        EstudianteDTO creado = estudianteService.agregarEstudiante(dto);
        ResponseDTO<EstudianteDTO> respuesta = ResponseDTO.<EstudianteDTO>builder()
                .data(creado)
                .message("Estudiante creado exitosamente")
                .httpStatus(HttpStatus.CREATED)
                .build();
        return new ResponseEntity<>(respuesta, HttpStatus.CREATED);
    }

    // Listar todos los estudiantes
    @GetMapping
    public ResponseEntity<ResponseDTO<List<EstudianteDTO>>> listar() {
        List<EstudianteDTO> lista = estudianteService.listarEstudiantes();
        ResponseDTO<List<EstudianteDTO>> respuesta = ResponseDTO.<List<EstudianteDTO>>builder()
                .data(lista)
                .message("Listado de estudiantes")
                .httpStatus(HttpStatus.OK)
                .build();
        return ResponseEntity.ok(respuesta);
    }

    // Eliminar estudiante
    @DeleteMapping("/{id}")
    public ResponseEntity<ResponseDTO<Void>> eliminar(@PathVariable Long id) {
        estudianteService.eliminarEstudiante(id);
        ResponseDTO<Void> respuesta = ResponseDTO.<Void>builder()
                .data(null)
                .message("Estudiante eliminado correctamente")
                .httpStatus(HttpStatus.NO_CONTENT)
                .build();
        return new ResponseEntity<>(respuesta, HttpStatus.NO_CONTENT);
    }

    // Editar estudiante
    @PutMapping("/{id}")
    public ResponseEntity<ResponseDTO<EstudianteDTO>> editar(@PathVariable Long id, @RequestBody EstudianteDTO dto) {
        EstudianteDTO actualizado = estudianteService.editarEstudiante(id, dto);
        ResponseDTO<EstudianteDTO> respuesta = ResponseDTO.<EstudianteDTO>builder()
                .data(actualizado)
                .message("Estudiante actualizado correctamente")
                .httpStatus(HttpStatus.OK)
                .build();
        return ResponseEntity.ok(respuesta);
    }

}
