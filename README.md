# Taller_avanzada-
# Taller Avanzada - API REST Videojuegos

API RESTful desarrollada con Spring Boot y Gradle.

## Tecnologías
- Java 21
- Spring Boot 3.5.11
- Spring Data JPA
- H2 Database (en memoria)
- Hibernate

## Endpoints
- GET /api/desarrolladoras` - Listar desarrolladoras
- POST /api/desarrolladoras` - Crear desarrolladora
- GET /api/videojuegos` - Listar videojuegos
- GET /api/videojuegos/{id}` - Obtener por ID
- POST /api/videojuegos` - Crear videojuego
- PUT /api/videojuegos/{id}` - Actualizar videojuego
- DELETE /api/videojuegos/{id}` - Eliminar videojuego
- GET /api/videojuegos/buscar?titulo=` - Buscar por título
- GET /api/videojuegos/rango-precio?min=&max=` - Buscar por rango de precio
- PATCH /api/videojuegos/{id}/descuento?porcentaje=` - Aplicar descuento

## Cómo correr el proyecto

./gradlew bootRun

