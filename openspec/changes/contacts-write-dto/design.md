## Context

`ContactsController` aplica `ContactDTO` en los endpoints GET, pero los endpoints de escritura (POST `/contacts` y PUT `/contacts/{id}`) aún reciben y devuelven la entidad `Contact` directamente. Esto rompe la consistencia del patrón DTO en el módulo y expone detalles internos del modelo (relaciones JPA, campos internos como `profile`).

El resto de controladores del proyecto sigue el mismo patrón DTO en GET; la siguiente etapa natural es aplicarlo también en los endpoints de escritura.

## Goals / Non-Goals

**Goals:**
- Crear `ContactRequest` como record DTO de entrada con los campos necesarios para crear/actualizar (`networkId`, `url`)
- Actualizar `POST /contacts` para aceptar `ContactRequest`
- Actualizar `PUT /contacts/{id}` para aceptar `ContactRequest` y devolver `ContactDTO`
- Actualizar `ContactsService` e `IContactsService` para usar `ContactRequest`

**Non-Goals:**
- Cambiar la lógica de negocio (validaciones, autenticación, ownership)
- Cambiar otros módulos fuera de `contacts`
- Añadir validaciones `@Valid` / Bean Validation (fuera del alcance)

## Decisions

### ContactRequest como record inmutable
Se usa `record` de Java consistente con el resto de DTOs del proyecto (`ContactDTO`, `NetworkDTO`, etc.).  
Campos: `Integer networkId`, `String url`.

### PUT devuelve ContactDTO
Actualmente devuelve `Contact`. Se cambia a `ContactDTO` para consistencia y para no exponer la entidad. El servicio ya tiene `toDto()` disponible.

### ContactsService recibe ContactRequest
En lugar de resolver el `networkId` en el controlador, el servicio sigue siendo responsable de buscar la entidad `Network` a partir del `networkId` del DTO, manteniendo la separación de responsabilidades.

## Risks / Trade-offs

- [Cambio de firma en IContactsService] → Es un cambio de interfaz; la única implementación es `ContactsService`, sin impacto en otros consumers
- [Clientes que llamen a POST/PUT con la entidad completa] → Los clientes actuales (frontend/Swagger) deberán adaptar el body; se documenta en tasks

## Open Questions

<!-- Ninguna -->
