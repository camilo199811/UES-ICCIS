package org.example.Domain.Proyecto;

import org.example.Domain.Entidades.Proyecto;

public class ProyectoInvestigacion extends Proyecto {
    private final double presupuesto; //Presupuesto del proyecto

    public ProyectoInvestigacion(String idProyecto, String nombreProyecto, String idPresupuesto, double presupuesto) {
        super(idProyecto, nombreProyecto, idPresupuesto);
        this.presupuesto = presupuesto;
    }
    public double getBudget() { return presupuesto; }
}
