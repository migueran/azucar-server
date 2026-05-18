## 1. Crear ContactRequest DTO

- [ ] 1.1 Crear `src/main/java/com/mrando/azucardj/DTO/ContactRequest.java` como record con campos `Integer networkId` y `String url`

## 2. Actualizar la interfaz del servicio

- [ ] 2.1 Actualizar `IContactsService.save()` para aceptar `ContactRequest` en lugar de `Contact`
- [ ] 2.2 Actualizar `IContactsService.update()` para aceptar `ContactRequest` en lugar de `Contact` y devolver `ContactDTO`

## 3. Actualizar ContactsService

- [ ] 3.1 Actualizar `ContactsService.save()` para aceptar `ContactRequest`: resolver `Profile` desde `username` y `Network` desde `networkId`
- [ ] 3.2 Actualizar `ContactsService.update()` para aceptar `ContactRequest` y devolver `ContactDTO`

## 4. Actualizar ContactsController

- [ ] 4.1 Cambiar el parámetro `@RequestBody Contact contact` a `@RequestBody ContactRequest contactRequest` en el método `save()`
- [ ] 4.2 Cambiar el parámetro `@RequestBody Contact contact` a `@RequestBody ContactRequest contactRequest` en el método `update()` y el tipo de retorno de `Contact` a `ContactDTO`
- [ ] 4.3 Eliminar el import de `Contact` si ya no se usa en el controlador

## 5. Verificación

- [ ] 5.1 Compilar el proyecto y resolver errores de compilación
- [ ] 5.2 Verificar en Swagger UI que POST y PUT de `/contacts` muestran el schema de `ContactRequest`
