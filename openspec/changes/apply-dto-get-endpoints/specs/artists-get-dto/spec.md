## ADDED Requirements

### Requirement: GET /artists retorna ArtistDTO
Los endpoints GET de `/artists` SHALL retornar `ArtistDTO` o `List<ArtistDTO>` en lugar de la entidad `Artist`.

#### Scenario: Listar todos los artistas
- **WHEN** el cliente hace GET `/artists`
- **THEN** el servidor retorna `200 OK` con una lista de objetos `ArtistDTO` (campos: `id`, `name`, `genres`)

#### Scenario: Obtener artista por ID
- **WHEN** el cliente hace GET `/artists/{id}` con un ID válido
- **THEN** el servidor retorna `200 OK` con un `ArtistDTO`

#### Scenario: Obtener artista por ID inexistente
- **WHEN** el cliente hace GET `/artists/{id}` con un ID que no existe
- **THEN** el servidor retorna `404 Not Found`

#### Scenario: Buscar artista por nombre
- **WHEN** el cliente hace GET `/artists/name/{name}`
- **THEN** el servidor retorna `200 OK` con un `ArtistDTO`

#### Scenario: Buscar artistas por género
- **WHEN** el cliente hace GET `/artists/genre/{idGenre}`
- **THEN** el servidor retorna `200 OK` con una lista de `ArtistDTO`

### Requirement: ArtistsService.fetch() retorna List<ArtistDTO>
El método `fetch()` de `ArtistsService` SHALL retornar `List<ArtistDTO>` mapeando cada entidad `Artist` al DTO correspondiente.

#### Scenario: Mapeo de entidad a DTO
- **WHEN** se invoca `ArtistsService.fetch()`
- **THEN** cada `Artist` retornado por el repositorio se convierte en `ArtistDTO` incluyendo la lista de `GenreDTO`
