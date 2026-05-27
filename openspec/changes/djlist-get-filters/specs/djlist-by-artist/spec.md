## ADDED Requirements

### Requirement: GET /lists/artist/{idArtist} retorna DjLists que contienen ese artista
El endpoint SHALL retornar todos los `DjListDTO` que contengan al menos un ítem cuyo tema incluya al artista indicado.

#### Scenario: DjLists encontradas para el artista
- **WHEN** el cliente hace `GET /lists/artist/7`
- **THEN** el servidor retorna `200 OK` con una lista de `DjListDTO` cuyos ítems tienen `theme.artists[].id = 7`

#### Scenario: Ninguna DjList para el artista
- **WHEN** el cliente hace `GET /lists/artist/99` y ninguna lista tiene ítems con ese artista
- **THEN** el servidor retorna `200 OK` con lista vacía `[]`

### Requirement: DjListRepository consulta por artista
`DjListRepository` SHALL exponer `findByItems_Theme_Artists_Id(Integer idArtist)` que retorna `List<DjList>`.

#### Scenario: Query derivada por artistas del tema del ítem
- **WHEN** se invoca `findByItems_Theme_Artists_Id(7)`
- **THEN** Spring Data JPA genera el JOIN `DjList → items → theme → artists` y filtra por `artists.id = 7`

### Requirement: IDjListsService declara findByArtist
`IDjListsService` SHALL declarar el método `findByArtist(Integer idArtist)` que retorna `List<DjListDTO>`.

#### Scenario: Contrato de interfaz
- **WHEN** se compila el proyecto
- **THEN** `DjListsService` implementa `findByArtist` sin error de compilación

### Requirement: DjListsService implementa findByArtist
`DjListsService.findByArtist(Integer idArtist)` SHALL invocar `djListRepository.findByItems_Theme_Artists_Id(idArtist)`, eliminar duplicados y mapear cada resultado con `toDto`.

#### Scenario: Mapeo de entidades a DTO sin duplicados
- **WHEN** se invoca `findByArtist(7)` y dos ítems de la misma lista comparten el artista
- **THEN** retorna `List<DjListDTO>` con la lista apareciendo una sola vez
