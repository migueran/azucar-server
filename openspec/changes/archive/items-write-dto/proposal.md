## Why

Los endpoints GET de `ItemsController` ya devuelven `ItemDTO`, pero el endpoint `POST /items` aún acepta y devuelve la entidad `Item` directamente. La entidad expone relaciones JPA complejas (`List<User> owner`, `Theme theme`, `DjList djLists`) que no deben ser enviadas por el cliente, rompiendo la consistencia del patrón DTO del proyecto.

## What Changes

- El endpoint `POST /items` pasará a aceptar `ItemRequest` DTO como body y devolverá `ItemDTO`
- Se creará la clase `ItemRequest` (record) con los campos necesarios para crear un ítem: `Integer themeId`, `Integer djListId`, `int initTime`, `int endTime`
- `ItemsService.save()` e `IItemsService.save()` se adaptarán para aceptar `ItemRequest` y devolver `ItemDTO`

## Capabilities

### New Capabilities

- `items-write-dto`: DTO de entrada (`ItemRequest`) para el endpoint POST de items; la salida de POST cambia a `ItemDTO`

### Modified Capabilities

<!-- No hay specs existentes de items en openspec/specs/ -->

## Impact

- `ItemsController`: método `save()`
- `ItemsService`: método `save()` (firma cambia)
- `IItemsService`: la interfaz se actualiza con la nueva firma
- Nueva clase `ItemRequest` en el paquete `DTO`
