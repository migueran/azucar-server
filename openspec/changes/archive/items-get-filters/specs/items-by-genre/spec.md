## ADDED Requirements

### Requirement: GET /items/genre/{idGenre} retorna ítems del género
El endpoint SHALL retornar todos los `ItemDTO` cuyo tema asociado pertenezca al género indicado.

#### Scenario: Ítems encontrados para el género
- **WHEN** el cliente hace `GET /items/genre/3`
- **THEN** el servidor retorna `200 OK` con una lista de `ItemDTO` cuyo campo `genres` incluye el género con `id=3`

#### Scenario: Ningún ítem para el género
- **WHEN** el cliente hace `GET /items/genre/99` y no existe ningún ítem con ese género
- **THEN** el servidor retorna `200 OK` con lista vacía `[]`

### Requirement: ItemsRepository consulta por género
`ItemsRepository` SHALL exponer el método `findByTheme_Genres_Id(Integer idGenre)` que retorna `List<Item>`.

#### Scenario: Query derivada por géneros del tema
- **WHEN** se invoca `findByTheme_Genres_Id(3)`
- **THEN** Spring Data JPA genera el JOIN `Item → theme → genres` y filtra por `genres.id = 3`

### Requirement: ItemsService delega findByGenre al repositorio
`ItemsService.findByGenre(Integer idGenre)` SHALL invocar `itemsRepository.findByTheme_Genres_Id(idGenre)` y mapear cada resultado a `ItemDTO`.

#### Scenario: Mapeo de entidades a DTO
- **WHEN** se invoca `findByGenre(3)`
- **THEN** retorna `List<ItemDTO>` construida con el constructor `ItemDTO(Item)`
