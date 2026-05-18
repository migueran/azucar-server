## Context

`ItemsController` aplica `ItemDTO` en todos los endpoints GET, pero `POST /items` recibe y devuelve la entidad `Item` directamente. La entidad tiene relaciones JPA complejas: `Theme theme` (OneToOne), `DjList djLists` (ManyToOne) y `List<User> owner` (ManyToMany). Enviar estas relaciones completas desde el cliente es innecesario y riesgoso; basta con los IDs de referencia.

El `ItemDTO` existente ya está construido desde la entidad via `ItemDTO(Item item)`, por lo que el servicio puede reutilizarlo como respuesta del POST.

## Goals / Non-Goals

**Goals:**
- Crear `ItemRequest` como record con `Integer themeId`, `Integer djListId`, `int initTime`, `int endTime`
- Actualizar `POST /items` para aceptar `ItemRequest` y devolver `ItemDTO`
- Actualizar `ItemsService.save()` e `IItemsService.save()` con las nuevas firmas
- El servicio construye la entidad `Item` resolviendo `Theme` y `DjList` desde sus repositorios

**Non-Goals:**
- Cambiar los endpoints GET ni DELETE (no existe DELETE actualmente)
- Añadir validaciones Bean Validation (`@Valid`)
- Gestionar el campo `owner` en la creación (no está expuesto en el controlador actual)

## Decisions

### ItemRequest sin `ownerId`
El `owner` de un `Item` no se establece en el `POST` actual (el campo no se usaba desde el cliente). Se omite en `ItemRequest` para mantener el scope mínimo.

### ItemsService resuelve Theme y DjList por ID
El servicio inyectará los repositorios necesarios (`ThemeRepository`, `DjListRepository`) para construir la entidad `Item` a partir de los IDs del DTO, manteniendo la separación de responsabilidades.

### POST devuelve ItemDTO
Actualmente devuelve `Item`. Se cambia a `ItemDTO` usando el `toDto()` existente en el servicio.

## Risks / Trade-offs

- [Cambio de firma en IItemsService] → La única implementación es `ItemsService`; sin impacto en otros consumers
- [themeId o djListId inexistentes] → Se lanzará excepción en el repositorio; comportamiento consistente con el resto del proyecto
