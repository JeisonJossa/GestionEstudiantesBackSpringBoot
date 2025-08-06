package com.prueba.estudiantes.dto;

import lombok.*;
import org.springframework.http.HttpStatus;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ResponseDTO<T> {
    private T data;
    private String message;
    private HttpStatus httpStatus;
}
