package org.example.Domain.Entidades;

import org.example.Domain.Proyecto.Enums.EstadoProyecto;

import java.util.*;

/*
Clase proyecto con atributos y algunos metodos para su funcionalidad
 */
public class Proyecto {
    protected final String idProyecto;
    protected final String nombreProyecto;
    protected final String idProfesor;
    protected EstadoProyecto estadoProyecto = EstadoProyecto.ACTIVO;

    protected final Set<String> participantes = new HashSet<>(); // Estudiantes que participan en el proyecto
    protected final Map<String, Evaluacion> evaluaciones = new HashMap<>(); // última evaluacion por estudiante

    protected Proyecto(String idProyecto, String nombreProyecto, String idProfesor) {
        if (idProyecto == null || idProyecto.isBlank()) throw new IllegalArgumentException("Id del proyecto es requerido");
        if (nombreProyecto == null || nombreProyecto.isBlank()) throw new IllegalArgumentException("El nombre del proyecto es requerido");
        if (idProfesor == null || idProfesor.isBlank()) throw new IllegalArgumentException("El proyecto debe contar con un profesor asignado");
        this.idProyecto = idProyecto;
        this.nombreProyecto = nombreProyecto;
        this.idProfesor = idProfesor;
    }

    /*
    Funcionalidad: Cada estudiante debe tener participación en al menos un proyecto, pero también pueden ser más,
    donde cada uno tendrá una calificación individual y un impacto en la evolución y evaluación del proyecto
     */
    public void addParticipante(String idEstudiante) {
        if (idEstudiante == null || idEstudiante.isBlank()) throw new IllegalArgumentException("El estudiante es requerido");
        participantes.add(idEstudiante);
    }

    public void addEvaluation(Evaluacion ev) {
        if (!participantes.contains(ev.getIdEstudiante()))
            throw new IllegalStateException("El estudiante " + ev.getIdEstudiante() + " no es participante del proyecto");
        evaluaciones.put(ev.getIdEstudiante(), ev);
        cerrarProyectoPorCalificacion();
    }

    /*
    Funcionalidad: una nota mala reduce la evaluación del proyecto, el cual si tiene el 50% de evaluaciones menores a 70 puntos en una escala sobre 100 será cerrado
     */
    protected void cerrarProyectoPorCalificacion() {
        if (evaluaciones.isEmpty()) return;
        long below = evaluaciones.values().stream().filter(e -> e.getNota() < 70.0).count();
        double ratio = (double) below / evaluaciones.size();
        if (ratio >= 0.5) estadoProyecto = EstadoProyecto.CERRADO; else estadoProyecto = EstadoProyecto.ACTIVO;
    }

    public String getIdProyecto() {
        return idProyecto;
    }

    public String getNombreProyecto() {
        return nombreProyecto;
    }

    public String getIdProfesor() {
        return idProfesor;
    }

    public EstadoProyecto getStatus() {
        return estadoProyecto;
    }

    public Set<String> getParticipantes() {
        return Collections.unmodifiableSet(participantes);
    }

    public Collection< Evaluacion> getEvaluaciones() {
        return Collections.unmodifiableCollection(evaluaciones.values());
    }

    @Override public String toString() {
        return "Proyecto{" + nombreProyecto + ", Profesor asignado=" + idProfesor + ", Estado del proyecto=" + estadoProyecto +
                ", Estudiantes=" + participantes.size() + ", Evaluaciones=" + evaluaciones.size() + "}";
    }
}
