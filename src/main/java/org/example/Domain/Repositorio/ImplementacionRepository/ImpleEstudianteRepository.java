package org.example.Domain.Repositorio.ImplementacionRepository;

import org.example.Domain.Entidades.Estudiante;
import org.example.Domain.Repositorio.EstudianteRepository;

import java.util.*;
import java.util.stream.Collectors;

public class ImpleEstudianteRepository  implements EstudianteRepository {

    private final Map<String, Estudiante> data = new HashMap<>();

    @Override
    public void crearEstudiante(Estudiante s) {
        data.put(s.getIdEstudiante(), s);
    }

    @Override
    public Optional<Estudiante> findById(String id) {
        return Optional.ofNullable(data.get(id));
    }

    @Override
    public List<Estudiante> findByPais(String codigoPais) {
        String k = codigoPais.toUpperCase();
        return data.values().stream().filter(s -> s.getCodigoPais().equals(k)).collect(Collectors.toList());

    }

    @Override
    public List<Estudiante> findAll() {
        return new ArrayList<>(data.values());
    }
}
