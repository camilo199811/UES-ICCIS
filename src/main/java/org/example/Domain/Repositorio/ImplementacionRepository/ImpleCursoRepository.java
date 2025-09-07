package org.example.Domain.Repositorio.ImplementacionRepository;

import org.example.Domain.Entidades.Curso;
import org.example.Domain.Repositorio.CursoRepository;

import java.util.*;
import java.util.stream.Collectors;

public class ImpleCursoRepository implements CursoRepository {
    private final Map<String, Curso> data = new HashMap<>();

    @Override
    public void crearCurso(Curso c) {
        data.put(c.getIdCurso(), c);
    }

    @Override
    public Optional<Curso> findById(String id) {
        return Optional.ofNullable(data.get(id));
    }

    @Override
    public List<Curso> findByProfesor(String idProfesor) {
        return data.values().stream().filter(c -> c.getIdProfesor().equals(idProfesor)).collect(Collectors.toList());

    }

    @Override
    public List<Curso> findAll() {
        return new ArrayList<>(data.values());
    }
}
