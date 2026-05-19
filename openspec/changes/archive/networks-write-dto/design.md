## Context

`NetworksController` aplica `NetworkDTO` en los tres endpoints GET, pero `POST /networks` y `PUT /networks/{id}` reciben y devuelven `Network` directamente. La entidad `Network` es simple (solo `id` y `name`), patrón idéntico al de `Genre`.

Los endpoints de escritura están protegidos con verificación de rol `admin`; esa lógica no cambia.

## Goals / Non-Goals

**Goals:**
- Crear `NetworkRequest` como record con un único campo `String name`
- Actualizar `POST /networks` para aceptar `NetworkRequest` y devolver `NetworkDTO`
- Actualizar `PUT /networks/{id}` para aceptar `NetworkRequest` y devolver `NetworkDTO`
- Actualizar `NetworksService` e `INetworksService` con las nuevas firmas

**Non-Goals:**
- Cambiar la lógica de autorización (verificación de rol `admin`)
- Modificar DELETE ni los endpoints GET
- Añadir validaciones Bean Validation (`@Valid`)

## Decisions

### NetworkRequest con solo `name`
El único campo editable de una red social es `name`; el `id` lo genera la BD. El record tiene un único campo, igual que `GenreRequest`.

### POST y PUT devuelven NetworkDTO
Actualmente devuelven `Network`. Se cambia a `NetworkDTO` para consistencia. `NetworksService` dispondrá de `toDto()` o usará el constructor `new NetworkDTO(network)`.

## Risks / Trade-offs

- [Cambio de firma en INetworksService] → La única implementación es `NetworksService`; sin impacto en otros consumers
- [ContactsService usa NetworkDTO internamente] → `ContactsService.update()` ya usa `NetworkDTO` como parámetro intermedio; no se ve afectado por este cambio
