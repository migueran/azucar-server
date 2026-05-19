## 1. Crear NetworkRequest DTO

- [x] 1.1 Crear `src/main/java/com/mrando/azucardj/DTO/NetworkRequest.java` como record con el campo `String name`

## 2. Actualizar la interfaz del servicio

- [x] 2.1 Actualizar `INetworksService.save()` para aceptar `NetworkRequest` y devolver `NetworkDTO`
- [x] 2.2 Actualizar `INetworksService.update()` para aceptar `NetworkRequest` y devolver `NetworkDTO`

## 3. Actualizar NetworksService

- [x] 3.1 Actualizar `NetworksService.save()`: construir `Network` a partir de `NetworkRequest`, persistir y retornar `new NetworkDTO(result)`
- [x] 3.2 Actualizar `NetworksService.update()`: usar `networkRequest.name()` para actualizar el nombre y retornar `new NetworkDTO(result)`

## 4. Actualizar NetworksController

- [x] 4.1 Cambiar `@RequestBody Network network` a `@RequestBody NetworkRequest networkRequest` y el tipo de retorno de `Network` a `NetworkDTO` en el método `save()`
- [x] 4.2 Cambiar `@RequestBody Network network` a `@RequestBody NetworkRequest networkRequest` y el tipo de retorno de `Network` a `NetworkDTO` en el método `update()`
- [x] 4.3 Eliminar el import de `Network` si ya no se usa en el controlador

## 5. Verificación

- [x] 5.1 Compilar el proyecto y resolver errores de compilación
- [ ] 5.2 Verificar en Swagger UI que POST y PUT de `/networks` muestran el schema de `NetworkRequest` y respuesta `NetworkDTO`
