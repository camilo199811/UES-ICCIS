package org.example.Domain.Entidades;

/*
Clase con atributos del estudiante
 */
public class Estudiante {

    private final String idEstudiante;
    private final String nombreEstudiante;
    private final String codigoPais;

    public Estudiante(String idEstudiante, String nombreEstudiante, String codigoPais) {
        if (idEstudiante == null || idEstudiante.isBlank()) throw new IllegalArgumentException("idEstudiante es requerido");
        if (nombreEstudiante == null || nombreEstudiante.isBlank()) throw new IllegalArgumentException("Nombre del estudiante es requerido");
        if (codigoPais == null || codigoPais.isBlank()) throw new IllegalArgumentException("Codigo del pais del estudiante es requerido");
        this.idEstudiante = idEstudiante;
        this.nombreEstudiante = nombreEstudiante;
        this.codigoPais = codigoPais.toUpperCase();
    }

    public String getIdEstudiante() {
        return idEstudiante;
    }

    public String getNombreEstudiante() {
        return nombreEstudiante;
    }

    public String getCodigoPais() {
        return codigoPais;
    }

    @Override
    public String toString() {
        return nombreEstudiante + " (" + codigoPais + ")";
    }
}
