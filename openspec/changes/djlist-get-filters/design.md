## Context

`DjList` tiene la siguiente cadena de relaciones JPA:
- `DjList.owner` → `@ManyToMany → User` (el filtro por owner ya existe en repositorio y controlador)
- `DjList.items` → `@OneToMany(mappedBy = "djLists") → Item`
- `Item.theme` → `@OneToOne → Theme`
- `Theme.genres` → `@ManyToMany → Genre`
- `Theme.artists` → `@ManyToMany → Artist`

`DjListRepository` actualmente solo expone `findByName` y `findByOwner(Integer)`. Los cuatro nuevos filtros requieren traversal de la cadena a través de `items`.

## Goals / Non-Goals

**Goals:**
- Cuatro endpoints GET nuevos: `/genre/{id}`, `/item/{id}`, `/theme/{id}`, `/artist/{id}`
- Queries derivadas Spring Data JPA en `DjListRepository` para cada traversal
- Métodos en `IDjListsService` / `DjListsService` que delegan en el repositorio y usan `toDto(DjList)` ya existente
- Todos los endpoints retornan `List<DjListDTO>`

**Non-Goals:**
- Modificar el filtro `/owner/{idOwner}` (ya correcto)
- Paginación o filtros combinados
- Cambios en `DjListDTO` o en el modelo

## Decisions

### 1. Spring Data JPA derived queries
Se usarán queries por convención de nombres en lugar de `@Query` JPQL. Esto mantiene coherencia con el resto del repositorio y evita SQL manual.

| Filtro  | Método repositorio                              | Navegación JPA                          |
|---------|-------------------------------------------------|-----------------------------------------|
| item    | `findByItems_Id(Integer idItem)`                | `DjList.items[].id`                     |
| theme   | `findByItems_Theme_Id(Integer idTheme)`         | `DjList.items[].theme.id`               |
| genre   | `findByItems_Theme_Genres_Id(Integer idGenre)`  | `DjList.items[].theme.genres[].id`      |
| artist  | `findByItems_Theme_Artists_Id(Integer idArtist)`| `DjList.items[].theme.artists[].id`     |

### 2. Reutilizar `toDto(DjList)` existente
`DjListsService` ya tiene el método privado `toDto(DjList)`. Todos los nuevos métodos de servicio lo reutilizan, evitando duplicación del mapeo.

### 3. Parámetro por ID entero en todos los filtros
Consistente con el patrón establecido en `items-get-filters`. Evita problemas de encoding con nombres que contienen tildes.

## Risks / Trade-offs

- **Profundidad del traversal y N+1**: `findByItems_Theme_Genres_Id` y `findByItems_Theme_Artists_Id` implican tres niveles de JOIN. Con `FetchType.LAZY` en `DjList.items` podría generar N+1 al llamar a `toDto` → Mitigación: el método `toDto` ya está anotado con `@Transactional` en los métodos de servicio existentes; aplicar `@Transactional` también a los nuevos métodos.
- **Duplicados en resultado**: Spring Data JPA puede retornar la misma DjList varias veces si contiene múltiples ítems que coinciden. → Mitigación: añadir `.distinct()` a los resultados del stream o usar `Set` en el repositorio si es necesario.
