package org.example.Domain.Repositorio;

import org.example.Domain.Entidades.Estudiante;

import java.util.List;
import java.util.Optional;

public interface EstudianteRepository {
    void crearEstudiante(Estudiante s);
    Optional<Estudiante> findById(String id);
    List<Estudiante> findByPais(String codigoPais);
    List<Estudiante> findAll();
}
