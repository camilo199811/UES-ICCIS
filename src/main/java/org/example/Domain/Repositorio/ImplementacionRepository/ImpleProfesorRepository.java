package org.example.Domain.Repositorio.ImplementacionRepository;

import org.example.Domain.Entidades.Profesor;
import org.example.Domain.Repositorio.ProfesorRepository;

import java.util.*;

public class ImpleProfesorRepository implements ProfesorRepository {

    private final Map<String, Profesor> data = new HashMap<>();
    @Override
    public void crearProfesor(Profesor p) {
        data.put(p.getIdProfesor(), p);
    }

    @Override
    public Optional<Profesor> findById(String id) {
        return Optional.ofNullable(data.get(id));
    }

    @Override
    public List<Profesor> findAll() {
        return new ArrayList<>(data.values());
    }
}
