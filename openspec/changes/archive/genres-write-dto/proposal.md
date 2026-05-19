## Why

Los endpoints GET de `GenresController` ya devuelven `GenreDTO`, pero los endpoints de escritura (`POST /genres` y `PUT /genres/{id}`) aún reciben y devuelven la entidad `Genre` directamente. Esto expone la capa de persistencia al cliente y rompe la consistencia del patrón DTO del proyecto.

## What Changes

- El endpoint `POST /genres` pasará a aceptar `GenreRequest` DTO como body y devolverá `GenreDTO`
- El endpoint `PUT /genres/{id}` pasará a aceptar `GenreRequest` DTO como body y devolverá `GenreDTO`
- Se creará la clase `GenreRequest` (record) con el único campo de entrada: `String name`
- `GenresService.save()` y `GenresService.update()` se adaptarán para aceptar `GenreRequest` y devolver `GenreDTO`
- `IGenresService` se actualizará con las nuevas firmas

## Capabilities

### New Capabilities

- `genres-write-dto`: DTO de entrada (`GenreRequest`) para los endpoints POST y PUT de genres; salidas de POST y PUT cambian a `GenreDTO`

### Modified Capabilities

<!-- No hay specs existentes de genres en openspec/specs/ -->

## Impact

- `GenresController`: métodos `save()` y `update()`
- `GenresService`: métodos `save()` y `update()` (firmas cambian)
- `IGenresService`: la interfaz se actualiza con las nuevas firmas
- Nueva clase `GenreRequest` en el paquete `DTO`
