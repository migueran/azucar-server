## 1. Crear ItemRequest DTO

- [ ] 1.1 Crear `src/main/java/com/mrando/azucardj/DTO/ItemRequest.java` como record con campos `Integer themeId`, `Integer djListId`, `int initTime`, `int endTime`

## 2. Actualizar la interfaz del servicio

- [ ] 2.1 Actualizar `IItemsService.save()` para aceptar `ItemRequest` y devolver `ItemDTO`

## 3. Actualizar ItemsService

- [ ] 3.1 Inyectar `ThemeRepository` y `DjListRepository` en `ItemsService` (si no están ya disponibles)
- [ ] 3.2 Actualizar `ItemsService.save()`: construir la entidad `Item` resolviendo `Theme` desde `themeId` y `DjList` desde `djListId`, persistir y retornar `toDto(result)`

## 4. Actualizar ItemsController

- [ ] 4.1 Cambiar `@RequestBody Item item` a `@RequestBody ItemRequest itemRequest` y el tipo de retorno de `Item` a `ItemDTO` en el método `save()`
- [ ] 4.2 Eliminar el import de `Item` si ya no se usa en el controlador

## 5. Verificación

- [ ] 5.1 Compilar el proyecto y resolver errores de compilación
- [ ] 5.2 Verificar en Swagger UI que `POST /items` muestra el schema de `ItemRequest` y respuesta `ItemDTO`
