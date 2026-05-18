## ADDED Requirements

### Requirement: ItemRequest DTO para el endpoint de creación
El sistema SHALL proveer un record `ItemRequest` en el paquete `DTO` con los campos `Integer themeId`, `Integer djListId`, `int initTime` e `int endTime`, usado como body en el endpoint `POST /items`.

#### Scenario: Crear ítem con datos válidos
- **WHEN** el cliente envía `{ "themeId": 5, "djListId": 2, "initTime": 0, "endTime": 210 }` al endpoint `POST /items`
- **THEN** el sistema persiste el nuevo ítem asociado al `Theme` con id `themeId` y al `DjList` con id `djListId`, y devuelve un `ItemDTO`

#### Scenario: Body incompatible rechazado
- **WHEN** el cliente envía un JSON que no puede deserializarse como `ItemRequest`
- **THEN** Spring devuelve 400 Bad Request automáticamente

### Requirement: POST /items acepta ItemRequest y devuelve ItemDTO
El endpoint `POST /items` SHALL aceptar `ItemRequest` como request body en lugar de la entidad `Item` y SHALL devolver `ItemDTO`.

#### Scenario: Creación exitosa devuelve ItemDTO
- **WHEN** el cliente envía `POST /items` con un body `ItemRequest` válido
- **THEN** el sistema responde HTTP 200 con un `ItemDTO` que refleja el ítem persistido

#### Scenario: themeId inexistente
- **WHEN** el cliente envía un `themeId` que no existe en la base de datos
- **THEN** el sistema lanza excepción (comportamiento existente sin cambios)
