package org.example.Domain.Proyecto;

import org.example.Domain.Comun.IdGenerador;
import org.example.Domain.Entidades.Proyecto;
import org.example.Domain.Proyecto.DTO.ProyectoDTO;
import org.example.Domain.Repositorio.ProfesorRepository;
import org.example.Domain.Repositorio.ProyectoRepository;

public abstract class FactoryCrearProyecto {

    private final ProfesorRepository profesorRepository;
    private final ProyectoRepository proyectoRepository;
    private final IdGenerador idGenerador;

    protected FactoryCrearProyecto(ProfesorRepository profesorRepository, ProyectoRepository proyectoRepository, IdGenerador idGenerador) {
        this.profesorRepository = profesorRepository;
        this.proyectoRepository  = proyectoRepository;
        this.idGenerador        = idGenerador;
    }

    /** Funcionalidad crear proyecto */
    public final Proyecto create(ProyectoDTO spec) {
        if (spec == null) throw new IllegalArgumentException("spec requerida");
        var prof = profesorRepository.findById(spec.idProfesor)
                .orElseThrow(() -> new IllegalArgumentException("Profesor no existe: " + spec.idProfesor));
        if (prof.hasProject())
            throw new IllegalStateException("El profesor ya tiene un proyecto asociado");

        String id = idGenerador.newId();
        Proyecto p = newProject(id, spec);        // <-- Factory Method
        proyectoRepository.crearProyecto(p);
        prof.asignarProyecto(p.getIdProyecto());           // profesor queda vinculado
        profesorRepository.crearProfesor(prof);                // persistimos el cambio
        return p;


    }
    protected abstract Proyecto newProject(String id, ProyectoDTO spec);
}
