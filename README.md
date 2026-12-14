# UTEQ — API REST de gestión de horarios de clase

Bases de la Programación Web · Unidad 1 · Tema 2.

Proyecto de laboratorio: Spring Boot 4.1.3, Java 27, Maven, Spring MVC, Spring Data JPA, Bean Validation y H2 embebida.

## Arquitectura

Cliente HTTP → DispatcherServlet → HorarioController → HorarioService → HorarioRepository → H2.

El modelo JPA (`HorarioClase`) representa la tabla `horarios_clase`; los DTO (`HorarioRequestDTO`, `HorarioPatchDTO`, `HorarioResponseDTO`) definen la entrada y salida de datos; `CodigoHorarioGenerator` deriva el identificador `HOR-0001` a partir del ID; y `GlobalExceptionHandler` centraliza las respuestas de error (`400`, `404`, `409`). Spring administra los componentes e inyecta sus dependencias por constructor.

## Endpoints

| Método | Ruta | Resultado |
| :--- | :--- | :--- |
| GET | `/api/horarios` | 200 |
| GET | `/api/horarios/{id}` | 200 / 404 |
| POST | `/api/horarios` | 201 / 400 / 409 |
| PUT | `/api/horarios/{id}` | 200 / 400 / 404 / 409 |
| PATCH | `/api/horarios/{id}` | 200 / 400 / 404 / 409 |
| DELETE | `/api/horarios/{id}` | 204 / 404 |
| GET | `/api/horarios/dia/{diaSemana}` | 200 |
| GET | `/api/horarios/docente/{docente}` | 200 |
| GET | `/api/horarios/activos` | 200 |
| GET | `/api/horarios/total` | 200 |

Ejemplo POST:

```json
{
  "asignatura": "Redes de Computadoras",
  "docente": "Ing. Carlos Mendoza",
  "diaSemana": "LUNES",
  "horaInicio": "07:30",
  "horaFin": "09:30",
  "aula": "LAB-101",
  "cupoMaximo": 30
}
