## Why

Los endpoints GET de `RolesController` ya devuelven `RoleDTO`, pero los endpoints de escritura (`POST /roles` y `PUT /roles/{id}`) aún reciben y devuelven la entidad `Role` directamente. Esto expone la capa de persistencia al cliente y rompe la consistencia del patrón DTO del proyecto.

## What Changes

- El endpoint `POST /roles` pasará a aceptar `RoleRequest` DTO como body y devolverá `RoleDTO`
- El endpoint `PUT /roles/{id}` pasará a aceptar `RoleRequest` DTO como body y devolverá `RoleDTO`
- Se creará la clase `RoleRequest` (record) con el campo de entrada: `String name` (nombre del rol como string, e.g. `"admin"`, `"creator"`, `"visitor"`)
- `RolesService.save()` y `RolesService.update()` se adaptarán para aceptar `RoleRequest` y devolver `RoleDTO`
- `IRolesService` se actualizará con las nuevas firmas

## Capabilities

### New Capabilities

- `roles-write-dto`: DTO de entrada (`RoleRequest`) para los endpoints POST y PUT de roles; salidas de POST y PUT cambian a `RoleDTO`

### Modified Capabilities

<!-- No hay specs existentes de roles en openspec/specs/ -->

## Impact

- `RolesController`: métodos `save()` y `update()`
- `RolesService`: métodos `save()` y `update()` (firmas cambian)
- `IRolesService`: la interfaz se actualiza con las nuevas firmas
- Nueva clase `RoleRequest` en el paquete `DTO`
