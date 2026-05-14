## ADDED Requirements

### Requirement: GET /roles retorna RoleDTO
Los endpoints GET de `/roles` SHALL retornar `RoleDTO` o `List<RoleDTO>` en lugar de la entidad `Role`.

#### Scenario: Listar todos los roles
- **WHEN** el cliente hace GET `/roles`
- **THEN** el servidor retorna `200 OK` con una lista de `RoleDTO` (campos: `id`, `name`)

#### Scenario: Obtener rol por ID
- **WHEN** el cliente hace GET `/roles/{id}` con un ID válido
- **THEN** el servidor retorna `200 OK` con un `RoleDTO`

#### Scenario: Buscar rol por nombre
- **WHEN** el cliente hace GET `/roles/name/{name}`
- **THEN** el servidor retorna `200 OK` con un `RoleDTO`

### Requirement: RolesService métodos de lectura retornan DTO
Los métodos `fetch()`, `findById()` y `findByRole()` de `RolesService` SHALL retornar `RoleDTO`/`List<RoleDTO>`.

#### Scenario: Mapeo de entidad a DTO
- **WHEN** se invoca cualquier método de lectura de `RolesService`
- **THEN** cada `Role` se convierte en `RoleDTO`
