## Why

Los endpoints GET de `DjListsController` ya devuelven `DjListDTO`, pero el endpoint de escritura `POST /lists` aún acepta la entidad `DjList` directamente. Esto rompe la consistencia del patrón DTO del proyecto y expone detalles internos del modelo JPA (relaciones, campos de infraestructura).

## What Changes

- El endpoint `POST /lists` pasará a aceptar un `DjListRequest` DTO como body en lugar de `DjList`
- Se creará la clase `DjListRequest` (record) con los campos necesarios para crear una lista: `String name` y `Integer ownerId`
- `DjListsService.save()` e `IDjListsService.save()` se adaptarán para aceptar `DjListRequest`

## Capabilities

### New Capabilities

- `djlist-write-dto`: DTO de entrada (`DjListRequest`) para el endpoint POST de DjLists

### Modified Capabilities

<!-- No hay specs existentes de djlists en openspec/specs/ -->

## Impact

- `DjListsController`: método `save()`
- `DjListsService`: método `save()` (firma cambia)
- `IDjListsService`: la interfaz se actualiza con la nueva firma
- Nueva clase `DjListRequest` en el paquete `DTO`
