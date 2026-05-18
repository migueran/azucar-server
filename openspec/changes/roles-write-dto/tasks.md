## 1. Crear RoleRequest DTO

- [x] 1.1 Crear `src/main/java/com/mrando/azucardj/DTO/RoleRequest.java` como record con el campo `String name`

## 2. Actualizar la interfaz del servicio

- [x] 2.1 Actualizar `IRolesService.save()` para aceptar `RoleRequest` y devolver `RoleDTO`
- [x] 2.2 Actualizar `IRolesService.update()` para aceptar `RoleRequest` y devolver `RoleDTO`

## 3. Actualizar RolesService

- [x] 3.1 Actualizar `RolesService.save()`: construir `Role` con `role.setRole(roleRequest.name())`, persistir y retornar `toDto(result)`
- [x] 3.2 Actualizar `RolesService.update()`: usar `roleRequest.name()` en `existingRole.setRole(...)` y retornar `toDto(result)`

## 4. Actualizar RolesController

- [x] 4.1 Cambiar `@RequestBody Role role` a `@RequestBody RoleRequest roleRequest` y el tipo de retorno de `Role` a `RoleDTO` en el método `save()`
- [x] 4.2 Cambiar `@RequestBody Role role` a `@RequestBody RoleRequest roleRequest` y el tipo de retorno de `Role` a `RoleDTO` en el método `update()`
- [x] 4.3 Eliminar el import de `Role` si ya no se usa en el controlador

## 5. Verificación

- [x] 5.1 Compilar el proyecto y resolver errores de compilación
- [ ] 5.2 Verificar en Swagger UI que POST y PUT de `/roles` muestran el schema de `RoleRequest` y respuesta `RoleDTO`
