## Context

`GenresController` aplica `GenreDTO` en los tres endpoints GET, pero `POST /genres` y `PUT /genres/{id}` reciben y devuelven `Genre` directamente. La entidad `Genre` es simple (solo `id` y `name`), por lo que la creación de `GenreRequest` es mínima.

Los endpoints de escritura están protegidos con verificación de rol `admin`; esa lógica no cambia.

## Goals / Non-Goals

**Goals:**
- Crear `GenreRequest` como record con un único campo `String name`
- Actualizar `POST /genres` para aceptar `GenreRequest` y devolver `GenreDTO`
- Actualizar `PUT /genres/{id}` para aceptar `GenreRequest` y devolver `GenreDTO`
- Actualizar `GenresService` e `IGenresService` con las nuevas firmas

**Non-Goals:**
- Cambiar la lógica de autorización (verificación de rol `admin`)
- Añadir validaciones Bean Validation (`@Valid`)
- Modificar el endpoint DELETE ni los GET

## Decisions

### GenreRequest con solo `name`
El único campo editable de un género es `name`; el `id` lo genera la BD. El record tiene un único campo.

### POST y PUT devuelven GenreDTO
Actualmente devuelven `Genre`. Se cambia a `GenreDTO` para consistencia. `GenresService` ya dispone de `toDto()`.

### GenresService.save() devuelve GenreDTO
El servicio construye la entidad `Genre`, la persiste y la convierte con `toDto()` antes de retornar.

## Risks / Trade-offs

- [Cambio de firma en IGenresService] → La única implementación es `GenresService`; sin impacto en otros consumers
- [formatGenres() usa Genre internamente] → Este helper del servicio no cambia; solo se modifican `save()` y `update()`
