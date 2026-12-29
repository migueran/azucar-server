## ADDED Requirements

### Requirement: GET /lists/genre/{idGenre} retorna DjLists que contienen ese género
El endpoint SHALL retornar todos los `DjListDTO` que contengan al menos un ítem cuyo tema tenga el género indicado.

#### Scenario: DjLists encontradas para el género
- **WHEN** el cliente hace `GET /lists/genre/3`
- **THEN** el servidor retorna `200 OK` con una lista de `DjListDTO` cuyos ítems incluyen al menos un tema con `genres[].id = 3`

#### Scenario: Ninguna DjList para el género
- **WHEN** el cliente hace `GET /lists/genre/99` y ninguna lista tiene ítems con ese género
- **THEN** el servidor retorna `200 OK` con lista vacía `[]`

### Requirement: DjListRepository consulta por género
`DjListRepository` SHALL exponer `findByItems_Theme_Genres_Id(Integer idGenre)` que retorna `List<DjList>`.

#### Scenario: Query derivada por géneros del tema del ítem
- **WHEN** se invoca `findByItems_Theme_Genres_Id(3)`
- **THEN** Spring Data JPA genera el JOIN `DjList → items → theme → genres` y filtra por `genres.id = 3`

### Requirement: DjListsService implementa findByGenre
`DjListsService.findByGenre(Integer idGenre)` SHALL invocar `djListRepository.findByItems_Theme_Genres_Id(idGenre)`, eliminar duplicados y mapear cada resultado con `toDto`.

#### Scenario: Mapeo de entidades a DTO sin duplicados
- **WHEN** se invoca `findByGenre(3)` y dos ítems de la misma lista comparten el género
- **THEN** retorna `List<DjListDTO>` con la lista apareciendo una sola vez
