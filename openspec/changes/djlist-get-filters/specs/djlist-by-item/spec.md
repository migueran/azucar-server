## ADDED Requirements

### Requirement: GET /lists/item/{idItem} retorna DjLists que contienen ese ítem
El endpoint SHALL retornar todos los `DjListDTO` que contengan el ítem indicado.

#### Scenario: DjLists encontradas para el ítem
- **WHEN** el cliente hace `GET /lists/item/42`
- **THEN** el servidor retorna `200 OK` con una lista de `DjListDTO` que contienen el ítem con `id=42`

#### Scenario: Ninguna DjList para el ítem
- **WHEN** el cliente hace `GET /lists/item/99` y ninguna lista contiene ese ítem
- **THEN** el servidor retorna `200 OK` con lista vacía `[]`

### Requirement: DjListRepository consulta por ítem
`DjListRepository` SHALL exponer `findByItems_Id(Integer idItem)` que retorna `List<DjList>`.

#### Scenario: Query derivada por id del ítem
- **WHEN** se invoca `findByItems_Id(42)`
- **THEN** Spring Data JPA genera el JOIN `DjList → items` y filtra por `items.id = 42`

### Requirement: IDjListsService declara findByItem
`IDjListsService` SHALL declarar el método `findByItem(Integer idItem)` que retorna `List<DjListDTO>`.

#### Scenario: Contrato de interfaz
- **WHEN** se compila el proyecto
- **THEN** `DjListsService` implementa `findByItem` sin error de compilación

### Requirement: DjListsService implementa findByItem
`DjListsService.findByItem(Integer idItem)` SHALL invocar `djListRepository.findByItems_Id(idItem)` y mapear cada resultado con `toDto`.

#### Scenario: Mapeo de entidades a DTO
- **WHEN** se invoca `findByItem(42)`
- **THEN** retorna `List<DjListDTO>` construida con `toDto(DjList)`
