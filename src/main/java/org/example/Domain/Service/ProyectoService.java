package org.example.Domain.Service;

import org.example.Domain.Entidades.Estudiante;
import org.example.Domain.Entidades.Evaluacion;
import org.example.Domain.Entidades.Proyecto;
import org.example.Domain.Proyecto.DTO.ProyectoDTO;
import org.example.Domain.Proyecto.FactoryCrearProyecto;
import org.example.Domain.Repositorio.EstudianteRepository;
import org.example.Domain.Repositorio.ProyectoRepository;

import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

public class ProyectoService {

    private final FactoryCrearProyecto proyecto;
    private final ProyectoRepository proyectoRepo;
    private final EstudianteRepository estudianteRepo;

    public ProyectoService(FactoryCrearProyecto proyecto, ProyectoRepository proyectoRepo, EstudianteRepository estudianteRepo) {
        this.proyecto = proyecto;
        this.proyectoRepo = proyectoRepo;
        this.estudianteRepo = estudianteRepo;
    }

    // Crear proyecto vía Factory Method
    public Proyecto createProject(ProyectoDTO spec) {
        return proyecto.create(spec);
    }

    // Agregar participante al proyecto
    public void addParticipant(String projectId, String studentId) {
        Proyecto p = proyectoRepo.findById(projectId).orElseThrow(() -> new IllegalArgumentException("Proyecto no existe"));
        estudianteRepo.findById(studentId).orElseThrow(() -> new IllegalArgumentException("Estudiante no existe"));
        p.addParticipante(studentId);
        proyectoRepo.crearProyecto(p);
    }

    // Registrar evaluación (y cerrar si aplica en base a la calificacion)
    public void evaluate(String projectId, String studentId, double score) {
        Proyecto p = proyectoRepo.findById(projectId).orElseThrow(() -> new IllegalArgumentException("Proyecto no existe"));
        p.addEvaluation(new Evaluacion(projectId, studentId, score));
        proyectoRepo.crearProyecto(p);
    }

    // Regla global: estudiantes sin participación en proyecto
    public List<Estudiante> studentsWithoutProjectParticipation() {
        List<String> withParticipation = proyectoRepo.findAll().stream()
                .flatMap(p -> p.getParticipantes().stream())
                .distinct()
                .collect(Collectors.toList());
        return estudianteRepo.findAll().stream()
                .filter(s -> withParticipation.stream().noneMatch(id -> Objects.equals(id, s.getIdEstudiante())))
                .collect(Collectors.toList());
    }
}
