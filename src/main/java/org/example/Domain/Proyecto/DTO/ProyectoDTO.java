package org.example.Domain.Proyecto.DTO;

import org.example.Domain.Proyecto.Enums.TipoProyecto;

/*
DTO con atributos que identifican un proyecto
 */
public class ProyectoDTO {
    public final String nombreProyecto;
    public final String idProfesor;
    public final TipoProyecto tipoProyecto;
    public final Double presupuesto; //Solo para proyectos de INVESTIGACION

    public ProyectoDTO(String nombreProyecto, String idProfesor, TipoProyecto tipoProyecto, Double presupuesto) {
        this.nombreProyecto = nombreProyecto;
        this.idProfesor = idProfesor;
        this.tipoProyecto = tipoProyecto;
        this.presupuesto = presupuesto;
    }
}
