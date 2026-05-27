## Context

`ItemsController` expone actualmente solo dos filtros — owner y theme — y ambos con un defecto: declaran `@RequestParam` en rutas que incluyen path variable (`/owner/{idOwner}`, `/theme/{idTheme}`). Además faltan tres filtros: genre, DjList y artist. Los métodos del servicio e interfaz ya existen parcialmente o devuelven `findAll()` sin filtrar, y el repositorio tiene las queries comentadas.

El modelo `Item` tiene las siguientes relaciones JPA:
- `owner`: `@ManyToMany → User`
- `theme`: `@OneToOne → Theme` (que a su vez tiene `artists: @ManyToMany → Artist` y `genres: @ManyToMany → Genre`)
- `djLists`: `@ManyToOne → DjList`

## Goals / Non-Goals

**Goals:**
- Cinco endpoints GET con path variables correctas: `/owner/{id}`, `/genre/{id}`, `/djlist/{id}`, `/theme/{id}`, `/artist/{id}`
- Queries derivadas Spring Data JPA en `ItemsRepository` para los cinco filtros
- Métodos `findByDjList` y `findByArtist` en `IItemsService` e `ItemsService`
- Todos los endpoints retornan `List<ItemDTO>` usando el constructor `ItemDTO(Item)`

**Non-Goals:**
- Paginación o sorting
- Filtros combinados (multi-criterio)
- Cambios en `ItemDTO` o en el modelo

## Decisions

### 1. Spring Data JPA derived queries
Se usarán queries derivadas por convención de nombres en lugar de `@Query` explícita. Esto elimina SQL/JPQL manual y mantiene coherencia con el resto del repositorio.

| Filtro    | Método repositorio                         | Navegación JPA              |
|-----------|--------------------------------------------|-----------------------------|
| owner     | `findByOwner_Id(Integer id)`               | `Item.owner[].id`           |
| theme     | `findByTheme_Id(Integer id)`               | `Item.theme.id`             |
| genre     | `findByTheme_Genres_Id(Integer id)`        | `Item.theme.genres[].id`    |
| djlist    | `findByDjLists_Id(Integer id)`             | `Item.djLists.id`           |
| artist    | `findByTheme_Artists_Id(Integer id)`       | `Item.theme.artists[].id`   |

### 2. Parámetro por ID (no por nombre)
Se usa `Integer id` en todos los filtros para garantizar unicidad y evitar problemas con tildes/mayúsculas en nombres. El controller recibe `@PathVariable Integer`.

### 3. Sin crear nuevos DTOs de request
Los filtros GET no necesitan body; el id llega como path variable. No se crea `ItemFilterRequest`.

## Risks / Trade-offs

- **Cardinalidad ManyToMany y N+1**: `findByOwner_Id` y `findByTheme_Artists_Id` generan joins sobre relaciones ManyToMany con `EAGER`. Si la tabla crece, puede impactar rendimiento → Mitigación: aceptable para el alcance actual; se puede añadir `@Query` con fetch join en el futuro.
- **Nombre de campo `djLists` vs `djList`**: el campo en el modelo se llama `djLists` (plural); la query derivada debe respetar el nombre exacto del campo.
