## ADDED Requirements

### Requirement: GET /networks retorna NetworkDTO
Los endpoints GET de `/networks` SHALL retornar `NetworkDTO` o `List<NetworkDTO>` en lugar de la entidad `Network`.

#### Scenario: Listar todas las redes
- **WHEN** el cliente hace GET `/networks`
- **THEN** el servidor retorna `200 OK` con una lista de `NetworkDTO` (campos: `id`, `name`)

#### Scenario: Obtener red por ID
- **WHEN** el cliente hace GET `/networks/{id}` con un ID válido
- **THEN** el servidor retorna `200 OK` con un `NetworkDTO`

#### Scenario: Buscar red por nombre
- **WHEN** el cliente hace GET `/networks/name/{name}`
- **THEN** el servidor retorna `200 OK` con un `NetworkDTO`

### Requirement: NetworksService métodos de lectura retornan DTO
Los métodos `fetch()`, `findById()` y `findByName()` de `NetworksService` SHALL retornar `NetworkDTO`/`List<NetworkDTO>`.

#### Scenario: Mapeo de entidad a DTO
- **WHEN** se invoca cualquier método de lectura de `NetworksService`
- **THEN** cada `Network` se convierte en `NetworkDTO`
