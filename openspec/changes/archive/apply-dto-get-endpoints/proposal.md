## Why

Los endpoints GET de la API actualmente retornan entidades JPA directamente, exponiendo detalles internos del modelo de datos (relaciones lazy, campos sensibles, ciclos de serialización). Los DTOs ya existen para todos los dominios pero sólo se aplican en `ThemesController` y en algunos métodos POST/PUT. Es necesario estandarizar el uso de DTOs en todos los GET para mantener contratos de API limpios y desacoplar el modelo de persistencia del modelo de respuesta.

## What Changes

- Los métodos GET de los servicios `ArtistsService`, `ContactsService`, `DjListsService`, `GenresService`, `ItemsService`, `NetworksService`, `RolesService`, `UsersService` y `VideosService` cambian su tipo de retorno a los DTOs correspondientes.
- Los controladores `ArtistsController`, `ContactsController`, `DjListsController`, `GenresController`, `ItemsController`, `NetworksController`, `RolesController`, `UserController` y `VideosController` actualizan sus métodos GET para retornar DTOs.
- Las interfaces de servicio en `service/Interfaces/` se actualizan para reflejar los nuevos tipos de retorno en los métodos de lectura.
- **BREAKING**: Los clientes que consumen los endpoints GET de los controladores afectados recibirán una respuesta con la estructura del DTO en lugar de la entidad completa.

## Capabilities

### New Capabilities
- `artists-get-dto`: Endpoints GET de `/artists` retornan `ArtistDTO` y `List<ArtistDTO>`
- `contacts-get-dto`: Endpoints GET de `/contacts` retornan `ContactDTO` y `List<ContactDTO>`
- `djlists-get-dto`: Endpoints GET de `/lists` retornan `DjListDTO` y `List<DjListDTO>`
- `genres-get-dto`: Endpoints GET de `/genres` retornan `GenreDTO` y `List<GenreDTO>`
- `items-get-dto`: Endpoints GET de `/items` retornan `ItemDTO` y `List<ItemDTO>`
- `networks-get-dto`: Endpoints GET de `/networks` retornan `NetworkDTO` y `List<NetworkDTO>`
- `roles-get-dto`: Endpoints GET de `/roles` retornan `RoleDTO` y `List<RoleDTO>`
- `users-get-dto`: Endpoints GET de `/users` retornan `UserProfileDTO` y `List<UserProfileDTO>`
- `videos-get-dto`: Endpoints GET de `/videos` retornan `VideoDTO` y `List<VideoDTO>`

### Modified Capabilities

## Impact

- **Servicios afectados**: `ArtistsService`, `ContactsService`, `DjListsService`, `GenresService`, `ItemsService`, `NetworksService`, `RolesService`, `UsersService`, `VideosService` y sus interfaces en `service/Interfaces/`.
- **Controladores afectados**: `ArtistsController`, `ContactsController`, `DjListsController`, `GenresController`, `ItemsController`, `NetworksController`, `RolesController`, `UserController`, `VideosController`.
- **Sin cambios en**: `HomeController`, `ThemesController` (ya usa DTOs), `AuthController` (no tiene GETs de dominio).
- **Sin nuevas dependencias**: todos los DTOs necesarios ya existen.
