package com.prueba.estudiantes.repository;

import com.prueba.estudiantes.entity.Estudiante;
import com.prueba.estudiantes.projection.EstudianteNombreEmailProjection;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EstudianteRepository extends JpaRepository<Estudiante, Long> {

    // Proyección para obtener solo nombre y email
    List<EstudianteNombreEmailProjection> findAllBy();

}
