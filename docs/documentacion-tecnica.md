# Documentación técnica
## Sistema de Renta de Vehículos

### 1. Introducción

El Sistema de Renta de Vehículos permite administrar las operaciones de renta y devolución de vehículos de una empresa. Su objetivo es facilitar el control de los vehículos disponibles, los clientes, los empleados y las rentas realizadas.

El sistema cuenta con una aplicación web desarrollada con Angular, un backend con Java y Spring Boot, y una base de datos PostgreSQL.

### 2. Análisis del problema

La empresa necesita llevar un control de sus vehículos y evitar que un mismo vehículo sea asignado a más de una renta activa.

Para resolver esta necesidad, se propone un sistema que permita registrar clientes, consultar y administrar vehículos, generar rentas, registrar devoluciones y consultar información general de las operaciones.

### 3. Requerimientos funcionales

1. El empleado debe iniciar sesión para acceder al sistema.
2. El sistema debe permitir consultar, registrar y administrar vehículos.
3. Los vehículos deben clasificarse en categorías: Económico, Sedán y SUV.
4. El sistema debe permitir registrar y consultar clientes.
5. El empleado debe poder registrar una renta seleccionando un cliente, un vehículo y un periodo.
6. Un vehículo rentado no debe poder asignarse a otra renta mientras la renta anterior esté activa.
7. El sistema debe permitir registrar la devolución de un vehículo.
8. Al devolver un vehículo, su estado debe actualizarse a disponible o mantenimiento, según corresponda.
9. El sistema debe mostrar información general de las rentas y la disponibilidad de los vehículos.

### 4. Requerimientos no funcionales

- **Seguridad:** autenticación mediante JWT y acceso para usuarios con rol EMPLOYEE.
- **Persistencia:** almacenamiento de información en PostgreSQL.
- **Arquitectura:** separación entre frontend, backend y base de datos.
- **Comunicación:** utilización de servicios REST para intercambiar información.
- **Validación:** aplicación de restricciones para evitar registros inválidos.

### 5. Arquitectura del sistema

El sistema utiliza una arquitectura de tres capas:

- **Frontend:** desarrollado con Angular. Presenta las pantallas de inicio de sesión, panel principal, vehículos, clientes y rentas.
- **Backend:** desarrollado con Java y Spring Boot. Procesa las solicitudes, aplica las reglas del negocio y controla el acceso mediante JWT.
- **Base de datos:** PostgreSQL almacena la información de categorías, vehículos, clientes, empleados y rentas.

#### Diagrama de arquitectura

```mermaid
flowchart TD
    A[Empleado] --> B[Frontend Angular]
    B -->|Solicitudes REST| C[Backend Spring Boot]
    C --> D[Autenticación JWT]
    C --> E[Reglas del negocio]
    E --> F[Base de datos PostgreSQL]
    F --> G[Categories]
    F --> H[Vehicles]
    F --> I[Customers]
    F --> J[Employees]
    F --> K[Rentals]
```

### 6. Diseño de la base de datos

La base de datos está compuesta por cinco tablas principales:

| Tabla | Descripción |
|---|---|
| categories | Almacena las categorías y tarifas diarias. |
| vehicles | Almacena los datos y el estado de los vehículos. |
| customers | Contiene los datos personales de los clientes. |
| employees | Contiene los datos de los empleados y sus credenciales. |
| rentals | Registra las rentas, sus fechas, costos y devoluciones. |

#### Relaciones entre tablas

- Una categoría puede estar relacionada con varios vehículos.
- Un cliente puede tener varias rentas.
- Un vehículo puede aparecer en diferentes registros de renta a lo largo del tiempo.
- Un empleado puede registrar varias rentas.
- Cada renta está relacionada con un cliente, un vehículo y un empleado.

#### Diagrama entidad-relación

```mermaid
erDiagram
    CATEGORIES ||--o{ VEHICLES : clasifica
    CUSTOMERS ||--o{ RENTALS : realiza
    VEHICLES ||--o{ RENTALS : participa
    EMPLOYEES ||--o{ RENTALS : registra

    CATEGORIES {
        int id PK
        varchar name
        varchar description
        numeric daily_rate
    }

    VEHICLES {
        int id PK
        int category_id FK
        varchar brand
        varchar model
        int year
        varchar license_plate
        varchar color
        numeric daily_rate
        varchar status
        boolean has_mechanical_issues
    }

    CUSTOMERS {
        int id PK
        varchar full_name
        varchar address
        date birth_date
        varchar phone
    }

    EMPLOYEES {
        int id PK
        varchar employee_number
        varchar full_name
        date birth_date
        varchar phone
        varchar username
        varchar password_hash
        varchar role
        boolean active
    }

    RENTALS {
        int id PK
        int customer_id FK
        int vehicle_id FK
        int employee_id FK
        date start_date
        date expected_end_date
        date actual_return_date
        numeric daily_rate_applied
        numeric total_cost
        varchar status
    }
```

### 7. Reglas del negocio

1. Solo los empleados autenticados pueden utilizar las funciones protegidas del sistema.
2. Para registrar una renta, el vehículo debe estar disponible y no presentar problemas mecánicos.
3. La fecha de finalización prevista no puede ser anterior a la fecha de inicio.
4. Cuando se registra una renta, el vehículo cambia al estado RENTADO.
5. Una renta activa no puede finalizarse más de una vez.
6. Al registrar una devolución, la renta cambia al estado FINALIZADA.
7. Si el vehículo presenta problemas mecánicos al regresar, cambia al estado MANTENIMIENTO. De lo contrario, cambia a DISPONIBLE.

### 8. Algoritmo para registrar una renta

**Objetivo:** registrar una renta y actualizar la disponibilidad del vehículo.

**Pasos:**

1. Recibir los datos del cliente, vehículo y periodo de renta.
2. Consultar si el vehículo existe.
3. Verificar que su estado sea DISPONIBLE.
4. Verificar que no presente problemas mecánicos.
5. Validar que la fecha de finalización sea igual o posterior a la fecha de inicio.
6. Calcular el costo de la renta.
7. Guardar el registro de la renta.
8. Actualizar el estado del vehículo a RENTADO.
9. Mostrar el resultado de la operación.

**Pseudocódigo:**

```text
INICIO
    Recibir datos de la renta

    SI el vehículo no está disponible ENTONCES
        Mostrar mensaje de error
    SINO
        SI el vehículo presenta problemas mecánicos ENTONCES
            Mostrar mensaje de error
        SINO
            Validar fechas
            Calcular costo de la renta
            Registrar renta
            Cambiar estado del vehículo a RENTADO
            Mostrar confirmación
        FIN SI
    FIN SI
FIN
```

### 9. Algoritmo para registrar una devolución

**Objetivo:** finalizar una renta y actualizar el estado del vehículo.

**Pasos:**

1. Consultar la renta seleccionada.
2. Verificar que se encuentre activa.
3. Registrar la fecha de devolución.
4. Actualizar el estado de la renta a FINALIZADA.
5. Verificar si el vehículo presenta problemas mecánicos.
6. Si presenta problemas, cambiar su estado a MANTENIMIENTO.
7. Si no presenta problemas, cambiar su estado a DISPONIBLE.
8. Confirmar la operación.

**Pseudocódigo:**

```text
INICIO
    Seleccionar renta

    SI la renta está activa ENTONCES
        Registrar devolución

        SI el vehículo presenta problemas mecánicos ENTONCES
            Cambiar estado a MANTENIMIENTO
        SINO
            Cambiar estado a DISPONIBLE
        FIN SI

        Finalizar renta
        Mostrar confirmación
    SINO
        Mostrar mensaje de error
    FIN SI
FIN
```

### 10. Seguridad y validaciones de la base de datos

La base de datos incluye restricciones para mantener la integridad de la información:

- Claves primarias para identificar los registros.
- Claves foráneas para relacionar las tablas.
- Campos obligatorios mediante NOT NULL.
- Valores únicos para nombres de categorías, placas, números de empleado y nombres de usuario.
- Restricciones CHECK para validar tarifas, años, estados y fechas.
- Índices para facilitar consultas relacionadas con estados, categorías, clientes y vehículos.

Las contraseñas de los empleados se almacenan mediante el campo `password_hash`, no como texto sin protección.

### 11. Tecnologías utilizadas

| Tecnología | Uso |
|---|---|
| Java 21 | Lenguaje del backend |
| Spring Boot 4.2.0 | Desarrollo de servicios REST |
| Maven | Administración y construcción del proyecto |
| Angular 22 | Desarrollo del frontend |
| Node.js 24 | Entorno para Angular |
| PostgreSQL 17 | Sistema de base de datos |
| JWT | Autenticación |
| Docker | Contenedor para la base de datos |
| Git y GitHub | Control de versiones y publicación |

### 12. Conclusión

El diseño del Sistema de Renta de Vehículos permite organizar las operaciones principales de la empresa mediante una aplicación web. La separación entre frontend, backend y base de datos facilita la organización del proyecto, mientras que las reglas del negocio ayudan a controlar la disponibilidad de los vehículos y el registro de las rentas y devoluciones.