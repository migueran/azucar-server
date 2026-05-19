## ADDED Requirements

### Requirement: NetworkRequest DTO para endpoints de escritura
El sistema SHALL proveer un record `NetworkRequest` en el paquete `DTO` con el campo `String name`, usado como body en los endpoints POST y PUT de networks.

#### Scenario: Crear NetworkRequest con nombre válido
- **WHEN** el cliente envía `{ "name": "Instagram" }` al endpoint `POST /networks` como administrador
- **THEN** el sistema persiste la nueva red social y devuelve un `NetworkDTO` con el `id` generado y el `name` indicado

#### Scenario: Actualizar NetworkRequest con nombre válido
- **WHEN** el cliente envía `{ "name": "Instagram Pro" }` al endpoint `PUT /networks/{id}` como administrador
- **THEN** el sistema actualiza el nombre de la red y devuelve un `NetworkDTO` con el `id` y el nuevo `name`

### Requirement: POST /networks acepta NetworkRequest y devuelve NetworkDTO
El endpoint `POST /networks` SHALL aceptar `NetworkRequest` como request body en lugar de `Network` y SHALL devolver `NetworkDTO`.

#### Scenario: Creación exitosa por administrador
- **WHEN** un usuario con rol `admin` envía `POST /networks` con body `NetworkRequest` válido
- **THEN** el sistema responde HTTP 200 con `NetworkDTO`

#### Scenario: Creación denegada a no-admin
- **WHEN** un usuario sin rol `admin` envía `POST /networks`
- **THEN** el sistema lanza `RuntimeException` (comportamiento existente sin cambios)

### Requirement: PUT /networks/{id} acepta NetworkRequest y devuelve NetworkDTO
El endpoint `PUT /networks/{id}` SHALL aceptar `NetworkRequest` como request body en lugar de `Network` y SHALL devolver `NetworkDTO`.

#### Scenario: Actualización exitosa por administrador
- **WHEN** un usuario con rol `admin` envía `PUT /networks/2` con body `NetworkRequest` válido
- **THEN** el sistema responde HTTP 200 con `NetworkDTO` actualizado

#### Scenario: Actualización denegada a no-admin
- **WHEN** un usuario sin rol `admin` envía `PUT /networks/{id}`
- **THEN** el sistema lanza `RuntimeException` (comportamiento existente sin cambios)
