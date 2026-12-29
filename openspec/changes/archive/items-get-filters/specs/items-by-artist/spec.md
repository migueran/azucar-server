## ADDED Requirements

### Requirement: GET /items/artist/{idArtist} retorna ítems del artista
El endpoint SHALL retornar todos los `ItemDTO` cuyo tema asociado incluya al artista indicado.

#### Scenario: Ítems encontrados para el artista
- **WHEN** el cliente hace `GET /items/artist/7`
- **THEN** el servidor retorna `200 OK` con una lista de `ItemDTO` cuyo campo `artists` incluye el artista con `id=7`

#### Scenario: Ningún ítem para el artista
- **WHEN** el cliente hace `GET /items/artist/99` y no existe ningún ítem con ese artista
- **THEN** el servidor retorna `200 OK` con lista vacía `[]`

### Requirement: ItemsRepository consulta por artista
`ItemsRepository` SHALL exponer el método `findByTheme_Artists_Id(Integer idArtist)` que retorna `List<Item>`.

#### Scenario: Query derivada por artistas del tema
- **WHEN** se invoca `findByTheme_Artists_Id(7)`
- **THEN** Spring Data JPA genera el JOIN `Item → theme → artists` y filtra por `artists.id = 7`

### Requirement: IItemsService declara findByArtist
`IItemsService` SHALL declarar el método `findByArtist(Integer idArtist)` que retorna `List<ItemDTO>`.

#### Scenario: Contrato de interfaz
- **WHEN** se compila el proyecto
- **THEN** `ItemsService` implementa `findByArtist` sin error de compilación

### Requirement: ItemsService implementa findByArtist
`ItemsService.findByArtist(Integer idArtist)` SHALL invocar `itemsRepository.findByTheme_Artists_Id(idArtist)` y mapear cada resultado a `ItemDTO`.

#### Scenario: Mapeo de entidades a DTO
- **WHEN** se invoca `findByArtist(7)`
- **THEN** retorna `List<ItemDTO>` construida con el constructor `ItemDTO(Item)`
