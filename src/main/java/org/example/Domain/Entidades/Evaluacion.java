package org.example.Domain.Entidades;

/*
Clase Evaluacion para almacenar notas del proyecto
 */
public class Evaluacion {
    private final String idProyecto;
    private final String idEstudiante;
    private final double nota;

    public Evaluacion(String idProyecto, String idEstudiante, double nota) {
        if (idProyecto == null || idProyecto.isBlank()) throw new IllegalArgumentException("Id del proyecto es requerido");
        if (idEstudiante == null || idEstudiante.isBlank()) throw new IllegalArgumentException("Id del estudiante es requerido");
        if (nota < 0 || nota > 100) throw new IllegalArgumentException("Evaluacion fuera de rango [0..100]");
        this.idProyecto = idProyecto;
        this.idEstudiante = idEstudiante;
        this.nota = nota;
    }

    public String getIdProyecto() {
        return idProyecto;
    }

    public String getIdEstudiante() {
        return idEstudiante;
    }

    public double getNota() {
        return nota;
    }
}
