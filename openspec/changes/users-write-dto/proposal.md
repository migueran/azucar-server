## Why

Los endpoints GET de `UserController` ya devuelven `UserProfileDTO`, pero el endpoint `PUT /users/{id}` aún acepta y devuelve la entidad `User` directamente. Esto expone la capa de persistencia al cliente y rompe la consistencia del patrón DTO del proyecto.

El proyecto ya dispone del record `UserRequest` (con `username` y `password`) usado en el flujo de autenticación. Reutilizarlo en el PUT evita crear un DTO redundante, ya que la actualización de `status` está cubierta por los endpoints PATCH `/disable` y `/enable`.

## What Changes

- El endpoint `PUT /users/{id}` pasará a aceptar `UserRequest` como body (ya existe en el paquete `DTO`) y devolverá `UserProfileDTO`
- `UsersService.update()` e `IUsersService.update()` se adaptarán para aceptar `UserRequest` y devolver `UserProfileDTO`
- **No se crea ninguna clase nueva**: se reutiliza `UserRequest`

## Capabilities

### New Capabilities

- `users-put-dto`: Aplicación de `UserRequest` como body de `PUT /users/{id}`; la salida cambia a `UserProfileDTO`

### Modified Capabilities

<!-- No hay specs existentes de users en openspec/specs/ -->

## Impact

- `UserController`: método `update()`
- `UsersService`: método `update()` (firma cambia)
- `IUsersService`: la interfaz se actualiza con la nueva firma
