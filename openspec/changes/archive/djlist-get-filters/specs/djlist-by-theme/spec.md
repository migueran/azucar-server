## ADDED Requirements

### Requirement: GET /lists/theme/{idTheme} retorna DjLists que contienen ese tema
El endpoint SHALL retornar todos los `DjListDTO` que contengan al menos un ítem asociado al tema indicado.

#### Scenario: DjLists encontradas para el tema
- **WHEN** el cliente hace `GET /lists/theme/10`
- **THEN** el servidor retorna `200 OK` con una lista de `DjListDTO` cuyos ítems tienen `theme.id = 10`

#### Scenario: Ninguna DjList para el tema
- **WHEN** el cliente hace `GET /lists/theme/99` y ninguna lista tiene ítems con ese tema
- **THEN** el servidor retorna `200 OK` con lista vacía `[]`

### Requirement: DjListRepository consulta por tema
`DjListRepository` SHALL exponer `findByItems_Theme_Id(Integer idTheme)` que retorna `List<DjList>`.

#### Scenario: Query derivada por tema del ítem
- **WHEN** se invoca `findByItems_Theme_Id(10)`
- **THEN** Spring Data JPA genera el JOIN `DjList → items → theme` y filtra por `theme.id = 10`

### Requirement: IDjListsService declara findByTheme
`IDjListsService` SHALL declarar el método `findByTheme(Integer idTheme)` que retorna `List<DjListDTO>`.

#### Scenario: Contrato de interfaz
- **WHEN** se compila el proyecto
- **THEN** `DjListsService` implementa `findByTheme` sin error de compilación

### Requirement: DjListsService implementa findByTheme
`DjListsService.findByTheme(Integer idTheme)` SHALL invocar `djListRepository.findByItems_Theme_Id(idTheme)`, eliminar duplicados y mapear cada resultado con `toDto`.

#### Scenario: Mapeo de entidades a DTO sin duplicados
- **WHEN** se invoca `findByTheme(10)` y varios ítems de la misma lista comparten el tema
- **THEN** retorna `List<DjListDTO>` con la lista apareciendo una sola vez
