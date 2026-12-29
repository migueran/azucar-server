## Why

`DjListsController` solo expone el filtro por `owner`. Se necesitan los filtros completos — por owner (existente), genre, item, theme y artist — para que los clientes puedan descubrir DjLists a partir de cualquier entidad relacionada. La cadena de relaciones `DjList → items → theme → genres/artists` ya existe en el modelo JPA pero no está expuesta como queries en el repositorio ni como endpoints.

## What Changes

- Confirmar que `GET /lists/owner/{idOwner}` ya está implementado y funciona correctamente (no requiere cambios)
- Añadir endpoint `GET /lists/genre/{idGenre}` para filtrar por género del tema de sus ítems
- Añadir endpoint `GET /lists/item/{idItem}` para filtrar por ítem contenido
- Añadir endpoint `GET /lists/theme/{idTheme}` para filtrar por tema de sus ítems
- Añadir endpoint `GET /lists/artist/{idArtist}` para filtrar por artista del tema de sus ítems
- Añadir queries derivadas Spring Data JPA en `DjListRepository` para los cuatro nuevos filtros
- Añadir métodos `findByItem`, `findByTheme`, `findByGenre`, `findByArtist` en `IDjListsService` e implementarlos en `DjListsService`

## Capabilities

### New Capabilities

- `djlist-by-genre`: Endpoint `GET /lists/genre/{idGenre}` que retorna `List<DjListDTO>` filtrando las listas que contienen ítems cuyo tema pertenece al género dado
- `djlist-by-item`: Endpoint `GET /lists/item/{idItem}` que retorna `List<DjListDTO>` filtrando las listas que contienen el ítem dado
- `djlist-by-theme`: Endpoint `GET /lists/theme/{idTheme}` que retorna `List<DjListDTO>` filtrando las listas que contienen ítems con el tema dado
- `djlist-by-artist`: Endpoint `GET /lists/artist/{idArtist}` que retorna `List<DjListDTO>` filtrando las listas que contienen ítems cuyo tema incluye al artista dado

### Modified Capabilities

<!-- GET /lists/owner/{idOwner} ya está implementado correctamente con @PathVariable; no hay cambio de contrato -->

## Impact

- `DjListRepository`: añadir `findByItems_Id`, `findByItems_Theme_Id`, `findByItems_Theme_Genres_Id`, `findByItems_Theme_Artists_Id`
- `IDjListsService` / `DjListsService`: añadir `findByItem`, `findByTheme`, `findByGenre`, `findByArtist`
- `DjListsController`: añadir cuatro endpoints GET con `@PathVariable` y anotaciones Swagger
- Sin cambios en modelo ni en `DjListDTO`
