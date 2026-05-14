## ADDED Requirements

### Requirement: GET /items retorna ItemDTO
Los endpoints GET de `/items` SHALL retornar `ItemDTO` o `List<ItemDTO>` en lugar de la entidad `Item`.

#### Scenario: Listar todos los items
- **WHEN** el cliente hace GET `/items`
- **THEN** el servidor retorna `200 OK` con una lista de `ItemDTO` (campos: `id`, `description`, `nameTheme`, `artists`, `genres`, `imageUrl`, `videoUrl`)

#### Scenario: Obtener item por ID
- **WHEN** el cliente hace GET `/items/{id}` con un ID válido
- **THEN** el servidor retorna `200 OK` con un `ItemDTO`

#### Scenario: Obtener items por propietario
- **WHEN** el cliente hace GET `/items/owner/{idOwner}`
- **THEN** el servidor retorna `200 OK` con una lista de `ItemDTO` del propietario indicado

#### Scenario: Obtener items por tema
- **WHEN** el cliente hace GET `/items/theme/{idTheme}`
- **THEN** el servidor retorna `200 OK` con una lista de `ItemDTO` del tema indicado

### Requirement: ItemsService métodos de lectura retornan DTO
Los métodos `fetch()`, `findById()`, `findByOwner()` y `findByTheme()` de `ItemsService` SHALL retornar `ItemDTO`/`List<ItemDTO>`.

#### Scenario: Mapeo de entidad a DTO
- **WHEN** se invoca cualquier método de lectura de `ItemsService`
- **THEN** cada `Item` se convierte en `ItemDTO` incluyendo artistas, géneros, imagen y vídeo
