## Context

`UserController` aplica `UserProfileDTO` en todos los endpoints GET. El único endpoint de escritura activo con cuerpo es `PUT /users/{id}`, que recibe y devuelve la entidad `User` directamente.

La actualización de `status` está separada en dos endpoints PATCH (`/disable`, `/enable`), por lo que el PUT solo necesita actualizar `username` y `password`. El record `UserRequest(String username, String password)` ya existe en el paquete `DTO` y cubre exactamente esos dos campos.

## Goals / Non-Goals

**Goals:**
- Reutilizar `UserRequest` como body de `PUT /users/{id}`
- Cambiar el tipo de retorno de `PUT /users/{id}` de `User` a `UserProfileDTO`
- Actualizar `UsersService.update()` e `IUsersService.update()` con las nuevas firmas

**Non-Goals:**
- Crear nuevas clases DTO (se reutiliza `UserRequest`)
- Cambiar los endpoints PATCH, DELETE ni los GET
- Exponer la actualización de `status` vía PUT (ya cubierto por PATCH)
- Añadir validaciones Bean Validation (`@Valid`)

## Decisions

### Reutilizar UserRequest en lugar de crear UserUpdateRequest
`UserRequest` tiene exactamente los campos necesarios (`username`, `password`). Crear un record adicional sería redundante. El contexto de uso (autenticación vs actualización) es manejado por el endpoint, no por el DTO.

### El servicio no actualiza `status` en update()
El método `update()` actual sí actualiza `status` desde la entidad recibida. Al cambiar a `UserRequest`, el `status` no se modifica en el PUT; permanece como estaba. La gestión de status queda exclusivamente en `disable()` y `enable()`.

### PUT devuelve UserProfileDTO
Actualmente devuelve `User`. Se cambia a `UserProfileDTO` usando el `toDto()` existente en el servicio.

## Risks / Trade-offs

- [Cambio de comportamiento: status ya no se actualiza en PUT] → Era un efecto secundario implícito; los clientes que dependieran de actualizar status via PUT deben usar los PATCH dedicados. Comportamiento más correcto y predecible.
- [Cambio de firma en IUsersService] → La única implementación es `UsersService`; sin impacto en otros consumers
