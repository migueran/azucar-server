## 1. Actualizar la interfaz del servicio

- [x] 1.1 Actualizar `IUsersService.update()` para aceptar `UserRequest` en lugar de `User` y devolver `UserProfileDTO`

## 2. Actualizar UsersService

- [x] 2.1 Actualizar `UsersService.update()`: usar `userRequest.username()` y `userRequest.password()` para actualizar los campos correspondientes (sin tocar `status`), persistir y retornar `toDto(result)`

## 3. Actualizar UserController

- [x] 3.1 Añadir el import de `UserRequest` en `UserController`
- [x] 3.2 Cambiar `@RequestBody User user` a `@RequestBody UserRequest userRequest` y el tipo de retorno de `User` a `UserProfileDTO` en el método `update()`
- [x] 3.3 Eliminar el import de `User` si ya no se usa en el controlador

## 4. Verificación

- [x] 4.1 Compilar el proyecto y resolver errores de compilación
- [ ] 4.2 Verificar en Swagger UI que `PUT /users/{id}` muestra el schema de `UserRequest` y respuesta `UserProfileDTO`
