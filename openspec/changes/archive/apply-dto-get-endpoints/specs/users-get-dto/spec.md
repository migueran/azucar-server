## ADDED Requirements

### Requirement: GET /users retorna UserProfileDTO
Los endpoints GET de `/users` SHALL retornar `UserProfileDTO` o `List<UserProfileDTO>` en lugar de la entidad `User`.

#### Scenario: Listar todos los usuarios
- **WHEN** el cliente hace GET `/users`
- **THEN** el servidor retorna `200 OK` con una lista de `UserProfileDTO` (campos: `id`, `username`, `name`, `lastName`, `email`, `contacts`)

#### Scenario: Obtener usuario por ID
- **WHEN** el cliente hace GET `/users/{id}` con un ID válido
- **THEN** el servidor retorna `200 OK` con un `UserProfileDTO`

#### Scenario: Buscar usuario por nombre
- **WHEN** el cliente hace GET `/users/name/{name}`
- **THEN** el servidor retorna `200 OK` con un `UserProfileDTO`

#### Scenario: Listar usuarios deshabilitados
- **WHEN** el cliente hace GET `/users/disabled`
- **THEN** el servidor retorna `200 OK` con una lista de `UserProfileDTO` de usuarios deshabilitados

### Requirement: UsersService métodos de lectura retornan DTO
Los métodos `fetch()`, `findById()`, `findByName()` y `fetchDisabled()` SHALL retornar `UserProfileDTO`/`List<UserProfileDTO>`.

#### Scenario: Mapeo de entidad a DTO
- **WHEN** se invoca cualquier método de lectura de `UsersService`
- **THEN** cada `User` se convierte en `UserProfileDTO` incluyendo la lista de `ContactDTO`
