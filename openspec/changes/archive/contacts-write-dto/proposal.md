## Why

Los endpoints GET de `ContactsController` ya devuelven `ContactDTO`, pero los endpoints de escritura (POST y PUT) aún aceptan y devuelven la entidad `Contact` directamente, exponiendo detalles internos del modelo y violando la consistencia del patrón DTO aplicado al resto del módulo.

## What Changes

- El endpoint `POST /contacts` pasará a aceptar un `ContactRequest` DTO como body en lugar de `Contact`
- El endpoint `PUT /contacts/{id}` pasará a aceptar un `ContactRequest` DTO como body y retornará `ContactDTO` en lugar de `Contact`
- Se creará la clase `ContactRequest` (record) con los campos necesarios para crear/actualizar un contacto
- `ContactsService.save()` e `ContactsService.update()` se adaptarán para aceptar `ContactRequest`

## Capabilities

### New Capabilities

- `contacts-write-dto`: DTO de entrada (`ContactRequest`) para los endpoints POST y PUT de contacts; salida de PUT cambia a `ContactDTO`

### Modified Capabilities

<!-- No hay specs existentes de contacts en openspec/specs/ -->

## Impact

- `ContactsController`: métodos `save()` y `update()`
- `ContactsService`: métodos `save()` y `update()` (firma cambia)
- `IContactsService`: la interfaz se actualiza con las nuevas firmas
- Nueva clase `ContactRequest` en el paquete `DTO`
