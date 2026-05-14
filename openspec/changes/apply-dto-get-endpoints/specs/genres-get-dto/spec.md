## ADDED Requirements

### Requirement: GET /genres retorna GenreDTO
Los endpoints GET de `/genres` SHALL retornar `GenreDTO` o `List<GenreDTO>` en lugar de la entidad `Genre`.

#### Scenario: Listar todos los géneros
- **WHEN** el cliente hace GET `/genres`
- **THEN** el servidor retorna `200 OK` con una lista de `GenreDTO` (campos: `id`, `name`)

#### Scenario: Obtener género por ID
- **WHEN** el cliente hace GET `/genres/{id}` con un ID válido
- **THEN** el servidor retorna `200 OK` con un `GenreDTO`

#### Scenario: Buscar género por nombre
- **WHEN** el cliente hace GET `/genres/name/{name}`
- **THEN** el servidor retorna `200 OK` con un `GenreDTO`

### Requirement: GenresService métodos de lectura retornan DTO
Los métodos `fetch()`, `findById()` y `findByName()` de `GenresService` SHALL retornar `GenreDTO`/`List<GenreDTO>`.

#### Scenario: Mapeo de entidad a DTO
- **WHEN** se invoca cualquier método de lectura de `GenresService`
- **THEN** cada `Genre` se convierte en `GenreDTO`
