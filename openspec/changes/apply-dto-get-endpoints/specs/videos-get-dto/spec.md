## ADDED Requirements

### Requirement: GET /videos retorna VideoDTO
Los endpoints GET de `/videos` SHALL retornar `VideoDTO` o `List<VideoDTO>` en lugar de la entidad `Video`.

#### Scenario: Listar todos los videos
- **WHEN** el cliente hace GET `/videos`
- **THEN** el servidor retorna `200 OK` con una lista de `VideoDTO` (campos: `id`, `name`, `url`)

#### Scenario: Obtener video por ID
- **WHEN** el cliente hace GET `/videos/{id}` con un ID válido
- **THEN** el servidor retorna `200 OK` con un `VideoDTO`

#### Scenario: Buscar video por nombre
- **WHEN** el cliente hace GET `/videos/name/{name}`
- **THEN** el servidor retorna `200 OK` con un `VideoDTO`

### Requirement: VideosService métodos de lectura retornan DTO
Los métodos `fetch()`, `findById()` y `findByName()` de `VideosService` SHALL retornar `VideoDTO`/`List<VideoDTO>`.

#### Scenario: Mapeo de entidad a DTO
- **WHEN** se invoca cualquier método de lectura de `VideosService`
- **THEN** cada `Video` se convierte en `VideoDTO`
