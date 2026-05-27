## 1. Repositorio — queries derivadas

- [ ] 1.1 Añadir `findByItems_Id(Integer idItem)` en `DjListRepository` (retorna `List<DjList>`)
- [ ] 1.2 Añadir `findByItems_Theme_Id(Integer idTheme)` en `DjListRepository`
- [ ] 1.3 Añadir `findByItems_Theme_Genres_Id(Integer idGenre)` en `DjListRepository`
- [ ] 1.4 Añadir `findByItems_Theme_Artists_Id(Integer idArtist)` en `DjListRepository`

## 2. Interfaz de servicio — IDjListsService

- [ ] 2.1 Añadir `List<DjListDTO> findByItem(Integer idItem)`
- [ ] 2.2 Añadir `List<DjListDTO> findByTheme(Integer idTheme)`
- [ ] 2.3 Añadir `List<DjListDTO> findByGenre(Integer idGenre)`
- [ ] 2.4 Añadir `List<DjListDTO> findByArtist(Integer idArtist)`

## 3. Servicio — DjListsService

- [ ] 3.1 Implementar `findByItem`: invocar `djListRepository.findByItems_Id(idItem)` y mapear con `toDto`; anotar con `@Transactional`
- [ ] 3.2 Implementar `findByTheme`: invocar `djListRepository.findByItems_Theme_Id(idTheme)`, eliminar duplicados con `.stream().distinct()` y mapear con `toDto`; anotar con `@Transactional`
- [ ] 3.3 Implementar `findByGenre`: invocar `djListRepository.findByItems_Theme_Genres_Id(idGenre)`, eliminar duplicados y mapear con `toDto`; anotar con `@Transactional`
- [ ] 3.4 Implementar `findByArtist`: invocar `djListRepository.findByItems_Theme_Artists_Id(idArtist)`, eliminar duplicados y mapear con `toDto`; anotar con `@Transactional`

## 4. Controlador — DjListsController

- [ ] 4.1 Añadir endpoint `GET /lists/item/{idItem}` con `@PathVariable`, anotaciones Swagger y delegación a `djListsService.findByItem`
- [ ] 4.2 Añadir endpoint `GET /lists/theme/{idTheme}` con `@PathVariable`, anotaciones Swagger y delegación a `djListsService.findByTheme`
- [ ] 4.3 Añadir endpoint `GET /lists/genre/{idGenre}` con `@PathVariable`, anotaciones Swagger y delegación a `djListsService.findByGenre`
- [ ] 4.4 Añadir endpoint `GET /lists/artist/{idArtist}` con `@PathVariable`, anotaciones Swagger y delegación a `djListsService.findByArtist`
