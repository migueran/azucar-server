## Why

Los endpoints GET de `NetworksController` ya devuelven `NetworkDTO`, pero los endpoints de escritura (`POST /networks` y `PUT /networks/{id}`) aún reciben y devuelven la entidad `Network` directamente. Esto expone la capa de persistencia al cliente y rompe la consistencia del patrón DTO del proyecto.

## What Changes

- El endpoint `POST /networks` pasará a aceptar `NetworkRequest` DTO como body y devolverá `NetworkDTO`
- El endpoint `PUT /networks/{id}` pasará a aceptar `NetworkRequest` DTO como body y devolverá `NetworkDTO`
- Se creará la clase `NetworkRequest` (record) con el único campo de entrada: `String name`
- `NetworksService.save()` y `NetworksService.update()` se adaptarán para aceptar `NetworkRequest` y devolver `NetworkDTO`
- `INetworksService` se actualizará con las nuevas firmas

## Capabilities

### New Capabilities

- `networks-write-dto`: DTO de entrada (`NetworkRequest`) para los endpoints POST y PUT de networks; salidas de POST y PUT cambian a `NetworkDTO`

### Modified Capabilities

<!-- No hay specs existentes de networks en openspec/specs/ -->

## Impact

- `NetworksController`: métodos `save()` y `update()`
- `NetworksService`: métodos `save()` y `update()` (firmas cambian)
- `INetworksService`: la interfaz se actualiza con las nuevas firmas
- Nueva clase `NetworkRequest` en el paquete `DTO`
