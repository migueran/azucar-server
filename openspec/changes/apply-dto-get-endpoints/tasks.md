## 1. Genres (más simple, sin relaciones anidadas)

- [ ] 1.1 Actualizar `IGenresService`: cambiar `fetch()` → `List<GenreDTO>`, `findById()` → `GenreDTO`, `findByName()` → `GenreDTO`
- [ ] 1.2 Actualizar `GenresService`: implementar `toDto(Genre)` y cambiar retorno de `fetch()`, `findById()`, `findByName()`
- [ ] 1.3 Actualizar `GenresController`: cambiar tipos de retorno de los tres métodos GET a `GenreDTO`/`List<GenreDTO>`

## 2. Networks (más simple, sin relaciones anidadas)

- [ ] 2.1 Actualizar `INetworksService`: cambiar `fetch()` → `List<NetworkDTO>`, `findById()` → `NetworkDTO`, `findByName()` → `NetworkDTO`
- [ ] 2.2 Actualizar `NetworksService`: implementar `toDto(Network)` y cambiar retorno de `fetch()`, `findById()`, `findByName()`
- [ ] 2.3 Actualizar `NetworksController`: cambiar tipos de retorno de los tres métodos GET a `NetworkDTO`/`List<NetworkDTO>`

## 3. Roles (más simple, sin relaciones anidadas)

- [ ] 3.1 Actualizar `IRolesService`: cambiar `fetch()` → `List<RoleDTO>`, `findById()` → `RoleDTO`, `findByRole()` → `RoleDTO`
- [ ] 3.2 Actualizar `RolesService`: implementar `toDto(Role)` y cambiar retorno de `fetch()`, `findById()`, `findByRole()`
- [ ] 3.3 Actualizar `RolesController`: cambiar tipos de retorno de los tres métodos GET a `RoleDTO`/`List<RoleDTO>`

## 4. Videos

- [ ] 4.1 Actualizar `IVideosService`: cambiar `fetch()` → `List<VideoDTO>`, `findById()` → `VideoDTO`, `findByName()` → `VideoDTO`
- [ ] 4.2 Actualizar `VideosService`: implementar `toDto(Video)` y cambiar retorno de `fetch()`, `findById()`, `findByName()`
- [ ] 4.3 Actualizar `VideosController`: cambiar tipos de retorno de los tres métodos GET a `VideoDTO`/`List<VideoDTO>`

## 5. Artists (con relaciones: List<Genre>)

- [ ] 5.1 Actualizar `IArtistsService`: cambiar `fetch()` → `List<ArtistDTO>`, `findById()` → `ArtistDTO`, `findByName()` → `ArtistDTO`, `findByGenre()` → `List<ArtistDTO>`
- [ ] 5.2 Actualizar `ArtistsService`: implementar `toDto(Artist)` mapeando géneros a `GenreDTO` y cambiar retorno de los métodos de lectura
- [ ] 5.3 Actualizar `ArtistsController`: cambiar tipos de retorno de los cuatro métodos GET a `ArtistDTO`/`List<ArtistDTO>`

## 6. Contacts (con relaciones: Network → NetworkDTO)

- [ ] 6.1 Actualizar `IContactsService`: cambiar `fetch()` → `List<ContactDTO>`, `findById()` → `ContactDTO`, `findByUserId()` → `List<ContactDTO>`
- [ ] 6.2 Actualizar `ContactsService`: implementar `toDto(Contact)` mapeando la red a `NetworkDTO` y cambiar retorno de los métodos de lectura
- [ ] 6.3 Actualizar `ContactsController`: cambiar tipos de retorno de los tres métodos GET a `ContactDTO`/`List<ContactDTO>`

## 7. Items (con relaciones: Theme, Artists, Genres, Video)

- [ ] 7.1 Actualizar `IItemsService`: cambiar `fetch()` → `List<ItemDTO>`, `findById()` → `ItemDTO`, `findByOwner()` → `List<ItemDTO>`, `findByTheme()` → `List<ItemDTO>`
- [ ] 7.2 Actualizar `ItemsService`: implementar `toDto(Item)` mapeando artistas, géneros e imagen/vídeo y cambiar retorno de los métodos de lectura
- [ ] 7.3 Actualizar `ItemsController`: cambiar tipos de retorno de los cuatro métodos GET a `ItemDTO`/`List<ItemDTO>`

## 8. DjLists (con relaciones: List<Item> → List<ItemDTO>)

- [ ] 8.1 Actualizar `IDjListsService`: cambiar `fetch()` → `List<DjListDTO>`, `findById()` → `DjListDTO`, `findByOwner()` → `List<DjListDTO>`
- [ ] 8.2 Actualizar `DjListsService`: implementar `toDto(DjList)` reutilizando el mapeo de `Item` a `ItemDTO` y cambiar retorno de los métodos de lectura
- [ ] 8.3 Actualizar `DjListsController`: cambiar tipos de retorno de los tres métodos GET a `DjListDTO`/`List<DjListDTO>`

## 9. Users (con relaciones: List<Contact> → List<ContactDTO>)

- [ ] 9.1 Actualizar `IUsersService`: cambiar `fetch()` → `List<UserProfileDTO>`, `findById()` → `UserProfileDTO`, `findByName()` → `UserProfileDTO`, `fetchDisabled()` → `List<UserProfileDTO>`
- [ ] 9.2 Actualizar `UsersService`: implementar `toDto(User)` mapeando contactos a `ContactDTO` y cambiar retorno de los métodos de lectura
- [ ] 9.3 Actualizar `UserController`: cambiar tipos de retorno de los cuatro métodos GET a `UserProfileDTO`/`List<UserProfileDTO>`

## 10. Verificación

- [ ] 10.1 Compilar el proyecto (`mvn compile`) y corregir errores de tipos
- [ ] 10.2 Verificar que los endpoints GET responden con la estructura DTO esperada
