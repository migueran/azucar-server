## ADDED Requirements

### Requirement: ContactRequest DTO para endpoints de escritura
El sistema SHALL proveer un record `ContactRequest` en el paquete `DTO` con los campos `Integer networkId` y `String url`, usado como body en los endpoints POST y PUT de contacts.

#### Scenario: Crear ContactRequest con datos válidos
- **WHEN** el cliente envía `{ "networkId": 1, "url": "https://example.com" }` al endpoint `POST /contacts`
- **THEN** el sistema crea el contacto asociándolo a la red con id `networkId` y al perfil del usuario autenticado

#### Scenario: Actualizar ContactRequest con datos válidos
- **WHEN** el cliente envía `{ "networkId": 2, "url": "https://nuevo.com" }` al endpoint `PUT /contacts/{id}`
- **THEN** el sistema actualiza el contacto y devuelve un `ContactDTO` con los datos actualizados

### Requirement: POST /contacts acepta ContactRequest
El endpoint `POST /contacts` SHALL aceptar `ContactRequest` como request body en lugar de la entidad `Contact`.

#### Scenario: Body incorrecto es rechazado
- **WHEN** el cliente envía un JSON que no corresponde a `ContactRequest`
- **THEN** Spring devuelve 400 Bad Request automáticamente por fallo de deserialización

### Requirement: PUT /contacts/{id} acepta ContactRequest y devuelve ContactDTO
El endpoint `PUT /contacts/{id}` SHALL aceptar `ContactRequest` como request body y SHALL devolver `ContactDTO` en lugar de `Contact`.

#### Scenario: Actualización exitosa devuelve ContactDTO
- **WHEN** el cliente envía `PUT /contacts/5` con un body `ContactRequest` válido
- **THEN** el sistema devuelve `ContactDTO` con `id`, `network` (como `NetworkDTO`) y `url` actualizados

#### Scenario: Contacto no pertenece al usuario
- **WHEN** el usuario autenticado intenta actualizar un contacto que no le pertenece
- **THEN** el sistema lanza `RuntimeException` y devuelve 500 (comportamiento existente sin cambios)
