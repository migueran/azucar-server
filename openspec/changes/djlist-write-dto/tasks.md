## 1. Crear DjListRequest DTO

- [ ] 1.1 Crear `src/main/java/com/mrando/azucardj/DTO/DjListRequest.java` como record con campos `String name` e `Integer ownerId`

## 2. Actualizar la interfaz del servicio

- [ ] 2.1 Actualizar `IDjListsService.save()` para aceptar `DjListRequest` en lugar de `DjList`

## 3. Actualizar DjListsService

- [ ] 3.1 Actualizar `DjListsService.save()` para aceptar `DjListRequest`: construir la entidad `DjList` a partir del DTO, resolviendo el `User` desde `ownerId` mediante el repositorio de usuarios

## 4. Actualizar DjListsController

- [ ] 4.1 Cambiar el parámetro `@RequestBody DjList djList` a `@RequestBody DjListRequest djListRequest` en el método `save()`
- [ ] 4.2 Eliminar el import de `DjList` si ya no se usa en el controlador

## 5. Verificación

- [ ] 5.1 Compilar el proyecto y resolver errores de compilación
- [ ] 5.2 Verificar en Swagger UI que `POST /lists` muestra el schema de `DjListRequest`
