## 1. Repositorio — queries derivadas

- [x] 1.1 Descomentar y corregir `findByOwner_Id(Integer id)` en `ItemsRepository` (retorna `List<Item>`)
- [x] 1.2 Añadir `findByTheme_Id(Integer idTheme)` en `ItemsRepository`
- [x] 1.3 Añadir `findByTheme_Genres_Id(Integer idGenre)` en `ItemsRepository`
- [x] 1.4 Añadir `findByDjLists_Id(Integer idDjList)` en `ItemsRepository`
- [x] 1.5 Añadir `findByTheme_Artists_Id(Integer idArtist)` en `ItemsRepository`

## 2. Interfaz de servicio — IItemsService

- [x] 2.1 Cambiar firma de `findByOwner` a `List<ItemDTO> findByOwner(Integer idOwner)`
- [x] 2.2 Cambiar firma de `findByGenre` a `List<ItemDTO> findByGenre(Integer idGenre)`
- [x] 2.3 Cambiar firma de `findByTheme` a `List<ItemDTO> findByTheme(Integer idTheme)`
- [x] 2.4 Añadir `List<ItemDTO> findByDjList(Integer idDjList)`
- [x] 2.5 Añadir `List<ItemDTO> findByArtist(Integer idArtist)`

## 3. Servicio — ItemsService

- [x] 3.1 Implementar `findByOwner`: invocar `itemsRepository.findByOwner_Id(idOwner)` y mapear con `ItemDTO::new`
- [x] 3.2 Implementar `findByTheme`: invocar `itemsRepository.findByTheme_Id(idTheme)` y mapear con `ItemDTO::new`
- [x] 3.3 Implementar `findByGenre`: invocar `itemsRepository.findByTheme_Genres_Id(idGenre)` y mapear con `ItemDTO::new`
- [x] 3.4 Implementar `findByDjList`: invocar `itemsRepository.findByDjLists_Id(idDjList)` y mapear con `ItemDTO::new`
- [x] 3.5 Implementar `findByArtist`: invocar `itemsRepository.findByTheme_Artists_Id(idArtist)` y mapear con `ItemDTO::new`

## 4. Controlador — ItemsController

- [x] 4.1 Corregir `getByOwner`: cambiar `@RequestParam` a `@PathVariable`
- [x] 4.2 Corregir `getByTheme`: cambiar `@RequestParam` a `@PathVariable`
- [x] 4.3 Añadir endpoint `GET /items/genre/{idGenre}` con `@PathVariable`, anotaciones Swagger y delegación a `itemsService.findByGenre`
- [x] 4.4 Añadir endpoint `GET /items/djlist/{idDjList}` con `@PathVariable`, anotaciones Swagger y delegación a `itemsService.findByDjList`
- [x] 4.5 Añadir endpoint `GET /items/artist/{idArtist}` con `@PathVariable`, anotaciones Swagger y delegación a `itemsService.findByArtist`
