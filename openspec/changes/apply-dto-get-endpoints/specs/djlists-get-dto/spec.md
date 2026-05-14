## ADDED Requirements

### Requirement: GET /lists retorna DjListDTO
Los endpoints GET de `/lists` SHALL retornar `DjListDTO` o `List<DjListDTO>` en lugar de la entidad `DjList`.

#### Scenario: Listar todas las listas
- **WHEN** el cliente hace GET `/lists`
- **THEN** el servidor retorna `200 OK` con una lista de `DjListDTO` (campos: `id`, `name`, `description`, `idOwner`, `ownerName`, `items`)

#### Scenario: Obtener lista por ID
- **WHEN** el cliente hace GET `/lists/{id}` con un ID válido
- **THEN** el servidor retorna `200 OK` con un `DjListDTO` incluyendo los `ItemDTO` de la lista

#### Scenario: Obtener listas por propietario
- **WHEN** el cliente hace GET `/lists/owner/{idOwner}`
- **THEN** el servidor retorna `200 OK` con una lista de `DjListDTO` del propietario indicado

### Requirement: DjListsService métodos de lectura retornan DTO
Los métodos `fetch()`, `findById()` y `findByOwner()` de `DjListsService` SHALL retornar `DjListDTO`/`List<DjListDTO>`.

#### Scenario: Mapeo de entidad a DTO
- **WHEN** se invoca cualquier método de lectura de `DjListsService`
- **THEN** cada `DjList` se convierte en `DjListDTO` incluyendo la lista de `ItemDTO`
