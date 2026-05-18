## 1. Crear GenreRequest DTO

- [ ] 1.1 Crear `src/main/java/com/mrando/azucardj/DTO/GenreRequest.java` como record con el campo `String name`

## 2. Actualizar la interfaz del servicio

- [ ] 2.1 Actualizar `IGenresService.save()` para aceptar `GenreRequest` y devolver `GenreDTO`
- [ ] 2.2 Actualizar `IGenresService.update()` para aceptar `GenreRequest` y devolver `GenreDTO`

## 3. Actualizar GenresService

- [ ] 3.1 Actualizar `GenresService.save()`: construir `Genre` a partir de `GenreRequest`, persistir y retornar `toDto(result)`
- [ ] 3.2 Actualizar `GenresService.update()`: usar `genreRequest.name()` para actualizar el nombre y retornar `toDto(result)`

## 4. Actualizar GenresController

- [ ] 4.1 Cambiar `@RequestBody Genre genre` a `@RequestBody GenreRequest genreRequest` y el tipo de retorno de `Genre` a `GenreDTO` en el método `save()`
- [ ] 4.2 Cambiar `@RequestBody Genre genre` a `@RequestBody GenreRequest genreRequest` y el tipo de retorno de `Genre` a `GenreDTO` en el método `update()`
- [ ] 4.3 Eliminar el import de `Genre` si ya no se usa en el controlador

## 5. Verificación

- [ ] 5.1 Compilar el proyecto y resolver errores de compilación
- [ ] 5.2 Verificar en Swagger UI que POST y PUT de `/genres` muestran el schema de `GenreRequest` y respuesta `GenreDTO`
