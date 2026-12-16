# Tutor Virtual ESUCAR — Backend Microservice (`BackendEsucar`)

Microservicio REST desarrollado en **Java y Spring Boot 3.4** para la gestión y persistencia de hitos de Trabajo de Título y banco de Preguntas Frecuentes (FAQ) de la aplicación móvil **Tutor Virtual ESUCAR**.

## Tecnologías Utilizadas

* **Lenguaje y Runtime:** Java 25
* **Framework:** Spring Boot 3.4.4 (Spring Web, Spring Data JPA, Jakarta Bean Validation)
* **Base de Datos:** H2 Database embebida con persistencia en archivo (`jdbc:h2:file:./data/esucar_db`)
* **Gestor de Dependencias:** Maven Wrapper (`mvnw.cmd`)
* **Arquitectura:** En capas (`Controller` → `Service` → `Repository` → `Entity`) con manejo global de excepciones (`GlobalExceptionHandler`)

## Estructura del Proyecto

```text
src/main/java/cl/esucar/tutorbackend/
├── controller/       # Controladores REST (/api/hitos, /api/faqs)
├── exception/        # Manejo centralizado de errores HTTP (GlobalExceptionHandler)
├── model/            # Entidades JPA (HitoTesisEntity, PreguntaFaqEntity)
├── repository/       # Interfaces Spring Data JPA
├── service/          # Lógica de negocio y validaciones
└── TutorBackendApplication.java
