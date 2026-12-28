# Superhéroes y Superpoderes (Ejercicio 3 · `@ManyToMany`)

Proyecto Spring Boot + Spring Data JPA + Thymeleaf + PostgreSQL correspondiente al **Ejercicio 3** de la práctica *Relaciones entre entidades y vistas con Thymeleaf*.

## Entidades y relación
- `Heroe` (`id`, `alias`, `ciudad`, `superpoderes` con `@ManyToMany` y `@JoinTable(name = "heroe_superpoder", joinColumns = @JoinColumn(name = "heroe_id"), inverseJoinColumns = @JoinColumn(name = "superpoder_id"))`)
- `Superpoder` (`id`, `nombre`, `nivel`)

## Base de datos
PostgreSQL en `localhost:5434/heroes_db`.

## Endpoints API REST
- `GET /api/superpoder`, `GET /api/superpoder/{id}`, `POST /api/superpoder`, `PUT /api/superpoder/{id}`, `DELETE /api/superpoder/{id}`
- `GET /api/heroe`, `GET /api/heroe/{id}`, `POST /api/heroe`, `PUT /api/heroe/{id}`, `DELETE /api/heroe/{id}`
- `GET /api/heroe/poder?nombre=Vuelo` — Búsqueda de héroes por nombre de superpoder (`findBySuperpoderesNombre`).

## Vistas Thymeleaf
- `/heroes` — Lista de héroes (alias, ciudad), enlace `Ver` y buscador por superpoder (`GET /heroes/buscar`).
- `/heroes/{id}` — Detalle del héroe con sus superpoderes y niveles (o `Aún está entrenando` si no tiene).
- `/superpoderes` — Gestión de superpoderes.

## Ejecución
```bash
./mvnw spring-boot:run
```
