## Context

El proyecto tiene una capa de DTOs completa para todos los dominios pero sólo `ThemesController`/`ThemesService` los usa en operaciones GET. Los demás controladores exponen entidades JPA directamente, lo que genera riesgo de serialización recursiva (e.g., `Artist` → `Genre` → `Artist`), exposición de campos no deseados y acoplamiento entre la API y el modelo de persistencia.

Los DTOs ya cubren todos los dominios afectados (`ArtistDTO`, `ContactDTO`, `DjListDTO`, `GenreDTO`, `ItemDTO`, `NetworkDTO`, `RoleDTO`, `UserProfileDTO`, `VideoDTO`). El patrón de referencia ya existe en `ThemesService` y `ThemesController`.

## Goals / Non-Goals

**Goals:**
- Que todos los métodos GET de los controladores afectados retornen DTOs.
- Que los métodos de lectura de los servicios afectados construyan y retornen DTOs.
- Que las interfaces de servicio (`IXxxService`) reflejen los nuevos tipos de retorno.
- Consistencia con el patrón ya establecido en `ThemesService`.

**Non-Goals:**
- Modificar endpoints POST, PUT o DELETE.
- Crear nuevos DTOs (todos ya existen).
- Cambiar la lógica de negocio ni el acceso a repositorios.
- Modificar `HomeController`, `ThemesController` ni `AuthController`.
- Paginación o filtros adicionales.

## Decisions

### 1. Conversión en la capa de servicio (no en el controlador)
El mapeo entidad → DTO se realiza en el servicio, igual que en `ThemesService`. El controlador sólo llama al servicio y retorna el resultado.

*Alternativa descartada*: mapeo en el controlador — viola la separación de responsabilidades y duplicaría lógica de mapeo.

### 2. Mapeo manual (sin MapStruct ni ModelMapper)
El proyecto ya usa mapeo manual en `ThemesService`. Se sigue el mismo patrón para evitar introducir nuevas dependencias.

*Alternativa descartada*: usar MapStruct — introduce una dependencia de compilación y requiere generar código adicional, excede el alcance de este cambio.

### 3. Un método privado `toDto()` por entidad en cada servicio
Cada servicio implementa un método `private XxxDTO toDto(Xxx entity)` para mantener el código legible y reutilizable dentro del servicio.

### 4. `null` como retorno cuando la entidad no existe
Si el repositorio no encuentra la entidad (`orElse(null)`), el servicio retorna `null` y el controlador retorna `404` (patrón ya existente en el proyecto).

## Risks / Trade-offs

- **Cambio rompiente en respuestas GET** → Los clientes (frontend, tests) que esperan el formato de entidad JPA necesitarán actualizar. Mitigación: documentar en el `proposal.md` como BREAKING.
- **Campos faltantes en DTO** → Si algún consumidor espera un campo que el DTO no incluye, habrá regresión silenciosa. Mitigación: revisar los DTOs contra los contratos actuales antes de hacer merge.
- **Listas anidadas costosas** → DTOs como `DjListDTO` incluyen `List<ItemDTO>` con `List<ArtistDTO>` anidados. Si las listas son grandes puede impactar en performance. Mitigación: fuera del alcance de este cambio; se puede abordar con paginación o proyecciones en un cambio posterior.

## Open Questions

- ¿`UserController.findByName()` actualmente retorna `String` (¿nombre de usuario?). ¿Debe retornar `UserProfileDTO` o mantener `String`? → Se asume que debe retornar `UserProfileDTO` alineándolo con el resto de los GETs.
- ¿`ContactsController.getContactsByUserId()` usa `userId` como `String` (username). ¿El servicio puede resolver el usuario por username para buscar los contactos? → Se asume que sí, el servicio ya tiene `findByUserId(String)`.
