## ADDED Requirements

### Requirement: GenreRequest DTO para endpoints de escritura
El sistema SHALL proveer un record `GenreRequest` en el paquete `DTO` con el campo `String name`, usado como body en los endpoints POST y PUT de genres.

#### Scenario: Crear GenreRequest con nombre válido
- **WHEN** el cliente envía `{ "name": "Jazz" }` al endpoint `POST /genres` como administrador
- **THEN** el sistema persiste el nuevo género y devuelve un `GenreDTO` con el `id` generado y el `name` indicado

#### Scenario: Actualizar GenreRequest con nombre válido
- **WHEN** el cliente envía `{ "name": "Jazz Fusion" }` al endpoint `PUT /genres/{id}` como administrador
- **THEN** el sistema actualiza el nombre del género y devuelve un `GenreDTO` con el `id` y el nuevo `name`

### Requirement: POST /genres acepta GenreRequest y devuelve GenreDTO
El endpoint `POST /genres` SHALL aceptar `GenreRequest` como request body en lugar de `Genre` y SHALL devolver `GenreDTO`.

#### Scenario: Creación exitosa por administrador
- **WHEN** un usuario con rol `admin` envía `POST /genres` con body `GenreRequest` válido
- **THEN** el sistema responde HTTP 200 con `GenreDTO`

#### Scenario: Creación denegada a no-admin
- **WHEN** un usuario sin rol `admin` envía `POST /genres`
- **THEN** el sistema lanza `RuntimeException` (comportamiento existente sin cambios)

### Requirement: PUT /genres/{id} acepta GenreRequest y devuelve GenreDTO
El endpoint `PUT /genres/{id}` SHALL aceptar `GenreRequest` como request body en lugar de `Genre` y SHALL devolver `GenreDTO`.

#### Scenario: Actualización exitosa por administrador
- **WHEN** un usuario con rol `admin` envía `PUT /genres/3` con body `GenreRequest` válido
- **THEN** el sistema responde HTTP 200 con `GenreDTO` actualizado

#### Scenario: Actualización denegada a no-admin
- **WHEN** un usuario sin rol `admin` envía `PUT /genres/{id}`
- **THEN** el sistema lanza `RuntimeException` (comportamiento existente sin cambios)
