package com.prueba.estudiantes.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EstudianteDTO {

    private Long id;

    private String nombre;

    private String email;

    private String carrera;

    private Integer semestre;

}