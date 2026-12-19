# Dentist_Manager_Backend

Backend de una aplicación web para la gestión de clínicas dentales. El proyecto busca facilitar la administración de pacientes y servir como base para incorporar nuevas funcionalidades de gestión clínica.

## Tecnologías

- Java

- Spring Boot

- Spring Data JPA

- Hibernate

- Maven

- PostgreSQL

- Docker

##Funcionalidades implementadas

- Registro de pacientes.

- Consulta de pacientes activos.

- Búsqueda de pacientes por nombre.

- Baja lógica de pacientes.

## API REST

| Método | Endpoint | Descripción |
|---|---|---|
| POST | `/api/patients` | Registrar paciente |
| GET | `/api/patients` | Consultar pacientes |
| GET | `/api/patients/search/{name}` | Buscar pacientes |
| PUT | `/api/patients/{id}/deactivate` | Dar de baja un paciente |

## Arquitectura

El backend sigue una estructura por capas:

- Controller: gestiona las peticiones HTTP.

- Service: contiene la lógica de negocio.

- Repository: gestiona el acceso a la base de datos.

- Entity: representa las entidades persistidas.

- DTO: define los datos intercambiados mediante la API.

## Estado del proyecto

En desarrollo. Se irán incorporando nuevas funcionalidades de gestión clínica a medida que avance el proyecto.
