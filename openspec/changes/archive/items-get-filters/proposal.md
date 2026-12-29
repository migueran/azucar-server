## Why

El controlador `ItemsController` solo expone filtros parciales (owner y theme) y con anotaciones incorrectas (`@RequestParam` en rutas con path variable). Se necesitan los cinco filtros completos — por owner, genre, DjList, theme y artist — correctamente implementados en toda la vertical (repositorio, servicio e interfaz).

## What Changes

- Corregir `getByOwner` y `getByTheme`: cambiar `@RequestParam` a `@PathVariable`
- Añadir endpoint `GET /items/genre/{idGenre}` para filtrar por género
- Añadir endpoint `GET /items/djlist/{idDjList}` para filtrar por DjList
- Añadir endpoint `GET /items/artist/{idArtist}` para filtrar por artista
- Añadir métodos de consulta en `ItemsRepository` (`findByTheme_Id`, `findByOwner_Id`, `findByTheme_Genres_Id`, `findByDjLists_Id`, `findByTheme_Artists_Id`)
- Actualizar `IItemsService` con los nuevos métodos `findByDjList` y `findByArtist`
- Implementar los nuevos métodos en `ItemsService` delegando en el repositorio

## Capabilities

### New Capabilities

- `items-by-genre`: Endpoint `GET /items/genre/{idGenre}` que retorna `List<ItemDTO>` filtrando por el id de género del tema asociado
- `items-by-djlist`: Endpoint `GET /items/djlist/{idDjList}` que retorna `List<ItemDTO>` filtrando por la DjList a la que pertenece el ítem
- `items-by-artist`: Endpoint `GET /items/artist/{idArtist}` que retorna `List<ItemDTO>` filtrando por el id de artista del tema asociado

### Modified Capabilities

<!-- No hay specs previos en openspec/specs/; los filtros owner y theme son correcciones de implementación, no cambios de contrato -->

## Impact

- `ItemsRepository`: añadir queries derivadas de Spring Data JPA para los cinco filtros
- `IItemsService` / `ItemsService`: añadir `findByDjList(Integer)` y `findByArtist(Integer)`; corregir implementaciones de `findByOwner` y `findByTheme`
- `ItemsController`: corregir `@RequestParam` → `@PathVariable` en owner y theme; añadir tres endpoints nuevos
- Sin cambios en modelo ni en DTO (`ItemDTO` se reutiliza)
