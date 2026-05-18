## 1. Genres (más simple, sin relaciones anidadas)

- [x] 1.1 Actualizar `IGenresService`: cambiar `fetch()` → `List<GenreDTO>`, `findById()` → `GenreDTO`, `findByName()` → `GenreDTO`
- [x] 1.2 Actualizar `GenresService`: implementar `toDto(Genre)` y cambiar retorno de `fetch()`, `findById()`, `findByName()`
- [x] 1.3 Actualizar `GenresController`: cambiar tipos de retorno de los tres métodos GET a `GenreDTO`/`List<GenreDTO>`

## 2. Networks (más simple, sin relaciones anidadas)

- [x] 2.1 Actualizar `INetworksService`: cambiar `fetch()` → `List<NetworkDTO>`, `findById()` → `NetworkDTO`, `findByName()` → `NetworkDTO`
- [x] 2.2 Actualizar `NetworksService`: implementar `toDto(Network)` y cambiar retorno de `fetch()`, `findById()`, `findByName()`
- [x] 2.3 Actualizar `NetworksController`: cambiar tipos de retorno de los tres métodos GET a `NetworkDTO`/`List<NetworkDTO>`

## 3. Roles (más simple, sin relaciones anidadas)

- [x] 3.1 Actualizar `IRolesService`: cambiar `fetch()` → `List<RoleDTO>`, `findById()` → `RoleDTO`, `findByRole()` → `RoleDTO`
- [x] 3.2 Actualizar `RolesService`: implementar `toDto(Role)` y cambiar retorno de `fetch()`, `findById()`, `findByRole()`
- [x] 3.3 Actualizar `RolesController`: cambiar tipos de retorno de los tres métodos GET a `RoleDTO`/`List<RoleDTO>`

## 4. Videos

- [x] 4.1 Actualizar `IVideosService`: cambiar `fetch()` → `List<VideoDTO>`, `findById()` → `VideoDTO`, `findByName()` → `VideoDTO`
- [x] 4.2 Actualizar `VideosService`: implementar `toDto(Video)` y cambiar retorno de `fetch()`, `findById()`, `findByName()`
- [x] 4.3 Actualizar `VideosController`: cambiar tipos de retorno de los tres métodos GET a `VideoDTO`/`List<VideoDTO>`

## 5. Artists (con relaciones: List<Genre>)

- [x] 5.1 Actualizar `IArtistsService`: cambiar `fetch()` → `List<ArtistDTO>`, `findById()` → `ArtistDTO`, `findByName()` → `ArtistDTO`, `findByGenre()` → `List<ArtistDTO>`
- [x] 5.2 Actualizar `ArtistsService`: implementar `toDto(Artist)` mapeando géneros a `GenreDTO` y cambiar retorno de los métodos de lectura
- [x] 5.3 Actualizar `ArtistsController`: cambiar tipos de retorno de los cuatro métodos GET a `ArtistDTO`/`List<ArtistDTO>`

## 6. Contacts (con relaciones: Network → NetworkDTO)

- [x] 6.1 Actualizar `IContactsService`: cambiar `fetch()` → `List<ContactDTO>`, `findById()` → `ContactDTO`, `findByUserId()` → `List<ContactDTO>`
- [x] 6.2 Actualizar `ContactsService`: implementar `toDto(Contact)` mapeando la red a `NetworkDTO` y cambiar retorno de los métodos de lectura
- [x] 6.3 Actualizar `ContactsController`: cambiar tipos de retorno de los tres métodos GET a `ContactDTO`/`List<ContactDTO>`

## 7. Items (con relaciones: Theme, Artists, Genres, Video)

- [x] 7.1 Actualizar `IItemsService`: cambiar `fetch()` → `List<ItemDTO>`, `findById()` → `ItemDTO`, `findByOwner()` → `List<ItemDTO>`, `findByTheme()` → `List<ItemDTO>`
- [x] 7.2 Actualizar `ItemsService`: implementar `toDto(Item)` mapeando artistas, géneros e imagen/vídeo y cambiar retorno de los métodos de lectura
- [x] 7.3 Actualizar `ItemsController`: cambiar tipos de retorno de los cuatro métodos GET a `ItemDTO`/`List<ItemDTO>`

## 8. DjLists (con relaciones: List<Item> → List<ItemDTO>)

- [x] 8.1 Actualizar `IDjListsService`: cambiar `fetch()` → `List<DjListDTO>`, `findById()` → `DjListDTO`, `findByOwner()` → `List<DjListDTO>`
- [x] 8.2 Actualizar `DjListsService`: implementar `toDto(DjList)` reutilizando el mapeo de `Item` a `ItemDTO` y cambiar retorno de los métodos de lectura
- [x] 8.3 Actualizar `DjListsController`: cambiar tipos de retorno de los tres métodos GET a `DjListDTO`/`List<DjListDTO>`

## 9. Users (con relaciones: List<Contact> → List<ContactDTO>)

- [x] 9.1 Actualizar `IUsersService`: cambiar `fetch()` → `List<UserProfileDTO>`, `findById()` → `UserProfileDTO`, `findByName()` → `UserProfileDTO`, `fetchDisabled()` → `List<UserProfileDTO>`
- [x] 9.2 Actualizar `UsersService`: implementar `toDto(User)` mapeando contactos a `ContactDTO` y cambiar retorno de los métodos de lectura
- [x] 9.3 Actualizar `UserController`: cambiar tipos de retorno de los cuatro métodos GET a `UserProfileDTO`/`List<UserProfileDTO>`

## 10. Verificación

- [x] 10.1 Compilar el proyecto (`mvn compile`) y corregir errores de tipos
- [x] 10.2 Verificar que los endpoints GET responden con la estructura DTO esperada
