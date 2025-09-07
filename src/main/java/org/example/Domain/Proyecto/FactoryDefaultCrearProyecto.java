package org.example.Domain.Proyecto;

import org.example.Domain.Comun.IdGenerador;
import org.example.Domain.Entidades.Proyecto;
import org.example.Domain.Proyecto.DTO.ProyectoDTO;
import org.example.Domain.Repositorio.ProfesorRepository;
import org.example.Domain.Repositorio.ProyectoRepository;



public class FactoryDefaultCrearProyecto extends FactoryCrearProyecto{
    public FactoryDefaultCrearProyecto(ProfesorRepository profesorRepository, ProyectoRepository proyectoRepository, IdGenerador idGenerador) {
        super(profesorRepository, proyectoRepository, idGenerador);
    }

    @Override
    protected Proyecto newProject(String id, ProyectoDTO spec) {
        switch (spec.tipoProyecto) {
            case INVESTIGACION:
                double budget = (spec.presupuesto == null ? 0.0 : spec.presupuesto);
                return new ProyectoInvestigacion(id, spec.nombreProyecto, spec.idProfesor, budget);
            case EXTENSION:
                return new ProyectoExtension(id, spec.nombreProyecto, spec.idProfesor);
            default:
                throw new IllegalArgumentException("Tipo de proyecto no soportado: " + spec.tipoProyecto);
        }
    }
}
