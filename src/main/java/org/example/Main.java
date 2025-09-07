package org.example;

import org.example.Domain.Comun.UuidGenerador;
import org.example.Domain.Entidades.Curso;
import org.example.Domain.Entidades.Estudiante;
import org.example.Domain.Entidades.Profesor;
import org.example.Domain.Entidades.Proyecto;
import org.example.Domain.Proyecto.DTO.ProyectoDTO;
import org.example.Domain.Proyecto.Enums.TipoProyecto;
import org.example.Domain.Proyecto.FactoryCrearProyecto;
import org.example.Domain.Proyecto.FactoryDefaultCrearProyecto;
import org.example.Domain.Repositorio.CursoRepository;
import org.example.Domain.Repositorio.EstudianteRepository;
import org.example.Domain.Repositorio.ImplementacionRepository.ImpleCursoRepository;
import org.example.Domain.Repositorio.ImplementacionRepository.ImpleEstudianteRepository;
import org.example.Domain.Repositorio.ImplementacionRepository.ImpleProfesorRepository;
import org.example.Domain.Repositorio.ImplementacionRepository.ImpleProyectoRepository;
import org.example.Domain.Repositorio.ProfesorRepository;
import org.example.Domain.Repositorio.ProyectoRepository;
import org.example.Domain.Service.ProyectoService;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        // Almacenar informacion en memoria
        EstudianteRepository studentRepo = new ImpleEstudianteRepository();
        ProfesorRepository profRepo = new ImpleProfesorRepository();
        CursoRepository courseRepo = new ImpleCursoRepository() ;
        ProyectoRepository projectRepo = new ImpleProyectoRepository();

        // Datos base
        var s1 = new Estudiante("S1", "Camilo Porras", "CO");
        var s2 = new Estudiante("S2", "Ana Silva", "BR");
        var s3 = new Estudiante("S3", "Marco Rossi", "IT");
        studentRepo.crearEstudiante(s1); studentRepo.crearEstudiante(s2); studentRepo.crearEstudiante(s3);

        var p1 = new Profesor("P1", "Dra. Gómez");
        var p2 = new Profesor("P2", "Dr. López");
        profRepo.crearProfesor(p1); profRepo.crearProfesor(p2);

        var c1 = new Curso("C1", "Bases de Datos", "P1");
        var c2 = new Curso("C2", "Algoritmos", "P1");
        var c3 = new Curso("C3", "Ingeniería de Software", "P2");
        courseRepo.crearCurso(c1); courseRepo.crearCurso(c2); courseRepo.crearCurso(c3);

        // Factory Method para proyectos
        FactoryCrearProyecto creator = new FactoryDefaultCrearProyecto(profRepo, projectRepo, new UuidGenerador());
        ProyectoService projectService = new ProyectoService(creator, projectRepo, studentRepo);


        // Crear proyecto de investigación para P1
        ProyectoDTO specResearch = new ProyectoDTO("BioAmazonia", "P1", TipoProyecto.INVESTIGACION, 120_000.0);
        Proyecto proj = projectService.createProject(specResearch);
        System.out.println("Creado: " + proj);

        // Intentar crear otro proyecto para el mismo profesor (Haciendo que falle)
        try {
            projectService.createProject(new ProyectoDTO("Extensión Salud", "P1", TipoProyecto.EXTENSION, null));
        } catch (Exception ex) {
            System.out.println("Regla (un solo proyecto por profesor): " + ex.getMessage());
        }

        // Participantes (cada estudiante debe estar en >=1 proyecto)
        projectService.addParticipant(proj.getIdProyecto(), "S1");
        projectService.addParticipant(proj.getIdProyecto(), "S2");

        // Evaluaciones: 2 notas (una mala y una buena) → 50% < 70 ⇒ se CIERRA
        projectService.evaluate(proj.getIdProyecto(), "S1", 65.0); // mala
        System.out.println("Estado tras 1 evaluación (65): " + projectRepo.findById(proj.getIdProyecto()).get().getStatus());
        projectService.evaluate(proj.getIdProyecto(), "S2", 90.0); // buena
        System.out.println("Estado tras 2 evaluaciones (65,90): " + projectRepo.findById(proj.getIdProyecto()).get().getStatus());

        // Añadimos otra mala para asegurar cierre
        projectService.evaluate(proj.getIdProyecto(), "S1", 40.0); // re-evaluación S1
        var finalProj = projectRepo.findById(proj.getIdProyecto()).get();
        System.out.println("Participantes: " + finalProj.getParticipantes());
        System.out.println("Evaluaciones: " + finalProj.getEvaluaciones().size());
        System.out.println("Estado final proyecto: " + finalProj.getStatus());

        // Validación global: estudiantes sin participación
        var missing = projectService.studentsWithoutProjectParticipation();
        System.out.println("Estudiantes SIN participación en algún proyecto: " + missing);
    }
}