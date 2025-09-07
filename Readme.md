# UES-ICCIS (Backend sin endpoints) — Patrón Creacional: Factory Method

Proyecto **Java 11 + Maven** que modela la lógica solicitada sin controladores HTTP (solo consola).
Se usa **Factory Method** para crear proyectos de forma **controlada** y **consistente**:

- **Reglas clave**:
  - Un **profesor** puede tener **máximo 1 proyecto** del ICCIS.
  - Cada **estudiante** debe participar al menos en **1 proyecto**.
  - Un proyecto se **cierra automáticamente** si **≥ 50%** de sus evaluaciones son **< 70/100**.

- **Por qué Factory Method**:
  - Todo pasa por una **“ventanilla única”** (`ProjectCreator.create`): valida que el profesor exista y no tenga otro proyecto, genera el ID y elige el **subtipo** correcto (`ResearchProject` o `ExtensionProject`).
  - Queda listo para crecer (agregar nuevos tipos sin tocar el resto).

## Requisitos
- **Java 11** o superior  
- **Maven 3.9+**

## Cómo compilar y ejecutar (consola)

# 1) Compilar
mvn -q -DskipTests=true package

# 2) Ejecutar la clase Main (sin crear JAR ejecutable)
java -cp target/classes org.example.Main