## ADDED Requirements

### Requirement: GET /items/djlist/{idDjList} retorna ítems de una DjList
El endpoint SHALL retornar todos los `ItemDTO` que pertenezcan a la DjList indicada.

#### Scenario: Ítems encontrados para la DjList
- **WHEN** el cliente hace `GET /items/djlist/5`
- **THEN** el servidor retorna `200 OK` con una lista de `ItemDTO` pertenecientes a la DjList con `id=5`

#### Scenario: Ningún ítem para la DjList
- **WHEN** el cliente hace `GET /items/djlist/99` y no existe ningún ítem con esa DjList
- **THEN** el servidor retorna `200 OK` con lista vacía `[]`

### Requirement: ItemsRepository consulta por DjList
`ItemsRepository` SHALL exponer el método `findByDjLists_Id(Integer idDjList)` que retorna `List<Item>`.

#### Scenario: Query derivada por DjList
- **WHEN** se invoca `findByDjLists_Id(5)`
- **THEN** Spring Data JPA genera el JOIN `Item → djLists` y filtra por `djLists.id = 5`

### Requirement: IItemsService declara findByDjList
`IItemsService` SHALL declarar el método `findByDjList(Integer idDjList)` que retorna `List<ItemDTO>`.

#### Scenario: Contrato de interfaz
- **WHEN** se compila el proyecto
- **THEN** `ItemsService` implementa `findByDjList` sin error de compilación

### Requirement: ItemsService implementa findByDjList
`ItemsService.findByDjList(Integer idDjList)` SHALL invocar `itemsRepository.findByDjLists_Id(idDjList)` y mapear cada resultado a `ItemDTO`.

#### Scenario: Mapeo de entidades a DTO
- **WHEN** se invoca `findByDjList(5)`
- **THEN** retorna `List<ItemDTO>` construida con el constructor `ItemDTO(Item)`
