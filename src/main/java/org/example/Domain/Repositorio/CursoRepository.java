package org.example.Domain.Repositorio;

import org.example.Domain.Entidades.Curso;

import java.util.List;
import java.util.Optional;

public interface CursoRepository {
    void crearCurso(Curso c);
    Optional<Curso> findById(String id);
    List<Curso> findByProfesor(String idProfesor);
    List<Curso> findAll();
}
