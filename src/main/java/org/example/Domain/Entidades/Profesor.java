package org.example.Domain.Entidades;

/*
Clase con atributos del profesor
 */
public class Profesor {
    private final String idProfesor;
    private final String nombreProfesor;
    private String idProyecto;

    public Profesor(String idProfesor, String nombreProfesor) {
        if (idProfesor == null || idProfesor.isBlank()) throw new IllegalArgumentException("id del profesor es requerido");
        if (nombreProfesor == null || nombreProfesor.isBlank()) throw new IllegalArgumentException("Nombre del profesor es requerido");
        this.idProfesor = idProfesor;
        this.nombreProfesor = nombreProfesor;
    }

    public void asignarProyecto(String idProyecto) {
        if (this.idProyecto != null) throw new IllegalStateException("El profesor ya tiene un proyecto asignado");
        this.idProyecto = idProyecto;
    }

    public boolean hasProject() { return idProyecto != null; }

    public String getIdProfesor() {
        return idProfesor;
    }

    public String getNombreProfesor() {
        return nombreProfesor;
    }

    public String getIdProyecto() {
        return idProyecto;
    }

    @Override
    public String toString() {
        return   nombreProfesor + (hasProject() ? " [El profesor esta asignado al proyecto=" + idProyecto + "]" : " [El profesor esta sin proyecto]");
    }
}
