package org.example.Domain.Entidades;

/*
Clase curso con sus respectivos atributos
 */
public class Curso {
    private final String idCurso;
    private final String nombreCurso;
    private final String idProfesor;//Profesor asignado para dar el curso

    public Curso(String idCurso, String nombreCurso, String idProfesor) {
        if (idCurso == null || idCurso.isBlank()) throw new IllegalArgumentException("id del curso es requerido");
        if (nombreCurso == null || nombreCurso.isBlank()) throw new IllegalArgumentException("Nombre del curso es requerido");
        if (idProfesor == null || idProfesor.isBlank()) throw new IllegalArgumentException("Profesor asignado para el curso es requerido");
        this.idCurso = idCurso;
        this.nombreCurso = nombreCurso;
        this.idProfesor = idProfesor;
    }

    public String getIdCurso() {
        return idCurso;
    }

    public String getNombreCurso() {
        return nombreCurso;
    }

    public String getIdProfesor() {
        return idProfesor;
    }

    @Override
    public String toString() {
        return nombreCurso + " (Profesor del curso=" + idProfesor + ")";
    }
}
