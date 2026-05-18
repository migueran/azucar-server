## ADDED Requirements

### Requirement: GET /contacts retorna ContactDTO
Los endpoints GET de `/contacts` SHALL retornar `ContactDTO` o `List<ContactDTO>` en lugar de la entidad `Contact`.

#### Scenario: Listar todos los contactos
- **WHEN** el cliente hace GET `/contacts`
- **THEN** el servidor retorna `200 OK` con una lista de `ContactDTO` (campos: `id`, `network` como `NetworkDTO`, `url`)

#### Scenario: Obtener contacto por ID
- **WHEN** el cliente hace GET `/contacts/{id}` con un ID válido
- **THEN** el servidor retorna `200 OK` con un `ContactDTO`

#### Scenario: Obtener contactos por usuario
- **WHEN** el cliente hace GET `/contacts/user/{userId}`
- **THEN** el servidor retorna `200 OK` con una lista de `ContactDTO` del usuario indicado

### Requirement: ContactsService métodos de lectura retornan DTO
Los métodos `fetch()`, `findById()` y `findByUserId()` de `ContactsService` SHALL retornar `ContactDTO`/`List<ContactDTO>`.

#### Scenario: Mapeo de entidad a DTO
- **WHEN** se invoca cualquier método de lectura de `ContactsService`
- **THEN** cada `Contact` se convierte en `ContactDTO` incluyendo la red (`NetworkDTO`)
