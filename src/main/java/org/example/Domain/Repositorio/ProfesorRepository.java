package org.example.Domain.Repositorio;

import org.example.Domain.Entidades.Profesor;

import java.util.List;
import java.util.Optional;

public interface ProfesorRepository {

    void crearProfesor(Profesor p);
    Optional<Profesor> findById(String id);
    List<Profesor> findAll();
}
