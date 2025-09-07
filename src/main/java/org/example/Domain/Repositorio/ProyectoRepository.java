package org.example.Domain.Repositorio;

import org.example.Domain.Entidades.Proyecto;

import java.util.List;
import java.util.Optional;

public interface ProyectoRepository {
    void crearProyecto(Proyecto p);
    Optional<Proyecto> findById(String id);
    Optional<Proyecto> findByProfesor(String idProfesor);
    List<Proyecto> findAll();
}
