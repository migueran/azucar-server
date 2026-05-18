## ADDED Requirements

### Requirement: DjListRequest DTO para el endpoint de creación
El sistema SHALL proveer un record `DjListRequest` en el paquete `DTO` con los campos `String name` e `Integer ownerId`, usado como body en el endpoint `POST /lists`.

#### Scenario: Crear DjList con datos válidos
- **WHEN** el cliente envía `{ "name": "Mi Lista", "ownerId": 3 }` al endpoint `POST /lists`
- **THEN** el sistema persiste la nueva `DjList` con el nombre indicado y el usuario con id `ownerId` como propietario

#### Scenario: Body sin name
- **WHEN** el cliente envía un JSON sin el campo `name`
- **THEN** Spring deserializa `name` como `null` y el servicio persiste con nombre nulo (comportamiento existente sin cambios)

### Requirement: POST /lists acepta DjListRequest
El endpoint `POST /lists` SHALL aceptar `DjListRequest` como request body en lugar de la entidad `DjList`.

#### Scenario: Creación exitosa
- **WHEN** el cliente envía `POST /lists` con un body `DjListRequest` válido
- **THEN** el sistema responde con HTTP 200 y la lista queda persistida

#### Scenario: Body incompatible rechazado
- **WHEN** el cliente envía un JSON que no puede deserializarse como `DjListRequest`
- **THEN** Spring devuelve 400 Bad Request automáticamente
