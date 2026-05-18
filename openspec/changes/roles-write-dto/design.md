## Context

`RolesController` aplica `RoleDTO` en los tres endpoints GET, pero `POST /roles` y `PUT /roles/{id}` reciben y devuelven `Role` directamente. La entidad `Role` es simple (solo `id` y `role` como String). `RoleDTO` ya convierte el String a un enum `RoleType` (`ADMIN`, `CREATOR`, `VISITOR`) via `RoleType.valueOf(role.getRole().toUpperCase())`.

A diferencia de `Genre` y `Network`, el campo de `Role` se llama `role` (String) internamente, no `name`. `RoleRequest` usará `String name` para alinearse con la convención de los demás DTOs de request del proyecto.

## Goals / Non-Goals

**Goals:**
- Crear `RoleRequest` como record con el campo `String name`
- Actualizar `POST /roles` para aceptar `RoleRequest` y devolver `RoleDTO`
- Actualizar `PUT /roles/{id}` para aceptar `RoleRequest` y devolver `RoleDTO`
- Actualizar `RolesService` e `IRolesService` con las nuevas firmas

**Non-Goals:**
- Cambiar la lógica de eliminación (DELETE) ni los endpoints GET
- Añadir validaciones Bean Validation (`@Valid`) ni verificación del enum `RoleType`
- Gestionar autenticación/autorización (el controlador no la tiene actualmente)

## Decisions

### RoleRequest con campo `String name`
Internamente la entidad usa `role.setRole(value)`, pero el DTO de request expone el campo como `name` para consistencia con `GenreRequest` y `NetworkRequest`. El servicio mapeará `roleRequest.name()` → `role.setRole(...)`.

### POST y PUT devuelven RoleDTO
Actualmente devuelven `Role`. Se cambia a `RoleDTO` usando el `toDto()` existente en el servicio.

## Risks / Trade-offs

- [Cambio de firma en IRolesService] → La única implementación es `RolesService`; sin impacto en otros consumers
- [Valor de name no válido para RoleType] → Si se envía un nombre que no coincide con `ADMIN`, `CREATOR` o `VISITOR`, `RoleType.valueOf()` lanzará `IllegalArgumentException` al construir el DTO de respuesta; comportamiento aceptable sin validación adicional en este scope
