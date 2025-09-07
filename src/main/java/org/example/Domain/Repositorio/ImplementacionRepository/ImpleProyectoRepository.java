package org.example.Domain.Repositorio.ImplementacionRepository;

import org.example.Domain.Entidades.Proyecto;
import org.example.Domain.Repositorio.ProyectoRepository;

import java.util.*;

public class ImpleProyectoRepository implements ProyectoRepository {
    private final Map<String, Proyecto> data = new HashMap<>();

    @Override
    public void crearProyecto(Proyecto p) {
        data.put(p.getIdProyecto(), p);
    }

    @Override
    public Optional<Proyecto> findById(String id) {
        return Optional.ofNullable(data.get(id));
    }

    @Override
    public Optional<Proyecto> findByProfesor(String idProfesor) {
        return data.values().stream().filter(p -> p.getIdProfesor().equals(idProfesor)).findFirst();

    }

    @Override
    public List<Proyecto> findAll() {
        return new ArrayList<>(data.values());
    }
}
