# Guía de instalación y pruebas
## Sistema de Renta de Vehículos

### 1. Requisitos previos

Para ejecutar el proyecto se necesitan las siguientes herramientas:

- Java 21.
- Maven (se incluye Maven Wrapper en el backend).
- Node.js y npm.
- Angular CLI.
- Docker Desktop con Docker Compose.
- PostgreSQL 17.

### 2. Estructura del proyecto

El repositorio contiene las siguientes carpetas principales:

- `backend/`: aplicación desarrollada con Java y Spring Boot.
- `frontend/`: interfaz desarrollada con Angular.
- `database/`: scripts SQL para crear las tablas y agregar datos iniciales.
- `docs/`: documentación técnica y guía de pruebas.

### 3. Iniciar la base de datos

Desde la carpeta principal del proyecto, crear un archivo `.env` con la variable:

```env
POSTGRES_PASSWORD=escribe_una_contrasena_local
```

Este archivo contiene información privada y no debe subirse al repositorio.

Abrir una terminal en la carpeta principal y ejecutar:

```bash
docker compose up -d
```

El servicio utiliza PostgreSQL 17 y expone el puerto `5434` en el equipo local.

La base de datos se llama `renta_vehiculos` y el usuario configurado es `postgres`.

### 4. Crear las tablas y cargar los datos iniciales

Conectar a la base de datos `renta_vehiculos` mediante pgAdmin o una herramienta compatible con PostgreSQL.

Ejecutar los scripts en este orden:

1. `database/ddl.sql`: crea las tablas, relaciones, restricciones e índices.
2. `database/dml.sql`: inserta los datos iniciales necesarios para utilizar el sistema.

### 5. Ejecutar el backend

Abrir una terminal en la carpeta `backend`.

Configurar las variables de conexión en la misma terminal. En Windows CMD:

```cmd
set DB_URL=jdbc:postgresql://localhost:5434/renta_vehiculos
set DB_USERNAME=postgres
set DB_PASSWORD=TU_CONTRASENA_LOCAL
set JWT_SECRET=TU_CLAVE_SECRETA
```

Sustituir los valores de ejemplo por los configurados localmente.

Ejecutar el backend:

```cmd
mvnw.cmd spring-boot:run
```

Cuando la aplicación inicie correctamente, estará disponible en:

`http://localhost:8080`

### 6. Ejecutar el frontend

Abrir otra terminal y entrar a la carpeta `frontend`:

```cmd
cd frontend
```

Instalar las dependencias (solo la primera vez):

```cmd
npm install
```

Iniciar Angular:

```cmd
ng serve
```

Abrir el navegador en:

`http://localhost:4200`

### 7. Pruebas funcionales manuales

Las siguientes pruebas se realizaron desde la interfaz de la aplicación:

| No. | Prueba | Resultado esperado |
|---|---|---|
| 1 | Iniciar sesión con un empleado registrado. | Acceso al sistema. |
| 2 | Consultar el listado de vehículos. | Mostrar los vehículos registrados. |
| 3 | Registrar un vehículo. | El vehículo aparece en el listado. |
| 4 | Consultar clientes. | Mostrar los clientes registrados. |
| 5 | Registrar un cliente. | El cliente aparece en el listado. |
| 6 | Crear una renta con un vehículo disponible. | Se registra la renta y el vehículo cambia a RENTADO. |
| 7 | Consultar el tablero principal. | Mostrar los datos y cantidades del sistema. |
| 8 | Registrar la devolución de una renta. | La renta se finaliza y el vehículo vuelve a estar DISPONIBLE cuando no presenta problemas mecánicos. |

### 8. Seguridad y validaciones

El sistema implementa autenticación mediante JWT para proteger las operaciones del backend.

La base de datos cuenta con llaves primarias, llaves foráneas y restricciones para mantener la integridad de los registros.

También se contemplan estados para vehículos y rentas, con el objetivo de controlar su disponibilidad y seguimiento.

### 9. Aspectos pendientes de verificación

- Las pruebas funcionales descritas se realizaron manualmente desde la aplicación.
- La ejecución completa de las pruebas automatizadas de backend no quedó verificada; por lo tanto, no se afirma que toda la suite de pruebas haya pasado.
- La ejecución mediante Docker Compose debe comprobarse en el equipo donde se instale el proyecto.
- Se recomienda probar nuevamente la conexión a PostgreSQL después de configurar las variables de entorno.

### 10. Direcciones de acceso

- Frontend: `http://localhost:4200`
- Backend: `http://localhost:8080`
- PostgreSQL: `localhost:5434`

