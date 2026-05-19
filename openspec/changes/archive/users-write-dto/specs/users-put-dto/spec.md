## ADDED Requirements

### Requirement: PUT /users/{id} acepta UserRequest y devuelve UserProfileDTO
El endpoint `PUT /users/{id}` SHALL aceptar `UserRequest` como request body en lugar de la entidad `User` y SHALL devolver `UserProfileDTO`.

#### Scenario: Actualización exitosa de username y password
- **WHEN** el cliente envía `PUT /users/3` con body `{ "username": "nuevo_user", "password": "nuevaPassword" }`
- **THEN** el sistema actualiza el `username` y `password` del usuario con id 3 y devuelve un `UserProfileDTO` con los datos actualizados

#### Scenario: Usuario no encontrado
- **WHEN** el cliente envía `PUT /users/{id}` con un id que no existe
- **THEN** el sistema devuelve `null` (comportamiento existente sin cambios)

#### Scenario: Body incompatible rechazado
- **WHEN** el cliente envía un JSON que no puede deserializarse como `UserRequest`
- **THEN** Spring devuelve 400 Bad Request automáticamente

### Requirement: status no se modifica en PUT /users/{id}
El endpoint `PUT /users/{id}` SHALL actualizar únicamente `username` y `password`; el campo `status` SHALL mantenerse sin cambios.

#### Scenario: status permanece intacto tras PUT
- **WHEN** el cliente envía `PUT /users/3` con un body `UserRequest` válido
- **THEN** el `status` del usuario 3 permanece igual que antes de la petición
