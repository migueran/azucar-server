## Context

`DjListsController` aplica `DjListDTO` en todos los endpoints GET, pero `POST /lists` recibe la entidad `DjList` directamente. La entidad expone relaciones JPA (`List<User> owner`, `List<Item> items`) que no deben ser populadas desde el cliente.

El patrón del proyecto (ver `ContactsController`, `ArtistsController`) usa DTOs de request para encapsular los datos de entrada y delegar al servicio la construcción de la entidad.

## Goals / Non-Goals

**Goals:**
- Crear `DjListRequest` como record con `String name` e `Integer ownerId`
- Actualizar `POST /lists` para aceptar `DjListRequest`
- Actualizar `DjListsService.save()` e `IDjListsService.save()` con la nueva firma

**Non-Goals:**
- Cambiar la lógica de persistencia (sin cambios de comportamiento)
- Añadir endpoints PUT/DELETE (no existen actualmente)
- Añadir validaciones Bean Validation (`@Valid`)

## Decisions

### DjListRequest con ownerId como Integer
El campo `owner` en `DjList` es `List<User>`, pero al crear una lista se asigna un único propietario. Se usa `Integer ownerId` para identificarlo, y el servicio buscará el `User` correspondiente.

### Firma de save() devuelve void
El controlador actual ignora el valor de retorno de `save()` (retorna `void`). No se cambia el tipo de retorno del servicio para minimizar el scope.

## Risks / Trade-offs

- [Cambio de firma en IDjListsService] → La única implementación es `DjListsService`; sin impacto en otros consumers
- [ownerId inválido] → Si el `User` no existe, se lanzará excepción en la capa de repositorio (comportamiento consistente con el resto)
