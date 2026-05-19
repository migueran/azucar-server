## ADDED Requirements

### Requirement: RoleRequest DTO para endpoints de escritura
El sistema SHALL proveer un record `RoleRequest` en el paquete `DTO` con el campo `String name`, usado como body en los endpoints POST y PUT de roles.

#### Scenario: Crear RoleRequest con nombre válido
- **WHEN** el cliente envía `{ "name": "creator" }` al endpoint `POST /roles`
- **THEN** el sistema persiste el nuevo rol y devuelve un `RoleDTO` con el `id` generado y el `name` como `RoleType`

#### Scenario: Actualizar RoleRequest con nombre válido
- **WHEN** el cliente envía `{ "name": "admin" }` al endpoint `PUT /roles/{id}`
- **THEN** el sistema actualiza el nombre del rol y devuelve un `RoleDTO` con el `id` y el nuevo `name` como `RoleType`

### Requirement: POST /roles acepta RoleRequest y devuelve RoleDTO
El endpoint `POST /roles` SHALL aceptar `RoleRequest` como request body en lugar de `Role` y SHALL devolver `RoleDTO`.

#### Scenario: Creación exitosa
- **WHEN** el cliente envía `POST /roles` con body `RoleRequest` válido
- **THEN** el sistema responde HTTP 200 con `RoleDTO`

#### Scenario: Body incompatible rechazado
- **WHEN** el cliente envía un JSON que no puede deserializarse como `RoleRequest`
- **THEN** Spring devuelve 400 Bad Request automáticamente

### Requirement: PUT /roles/{id} acepta RoleRequest y devuelve RoleDTO
El endpoint `PUT /roles/{id}` SHALL aceptar `RoleRequest` como request body en lugar de `Role` y SHALL devolver `RoleDTO`.

#### Scenario: Actualización exitosa
- **WHEN** el cliente envía `PUT /roles/2` con body `RoleRequest` válido
- **THEN** el sistema responde HTTP 200 con `RoleDTO` actualizado

#### Scenario: Rol no encontrado
- **WHEN** el cliente envía `PUT /roles/{id}` con un id inexistente
- **THEN** el sistema devuelve `null` (comportamiento existente sin cambios)
