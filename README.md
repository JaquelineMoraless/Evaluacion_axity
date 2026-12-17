# Sistema de Renta de Vehículos

## 1. Descripción del proyecto

Sistema web para administrar la renta de vehículos de una empresa. Permite gestionar clientes, vehículos, categorías, rentas, devoluciones y consultar reportes generales.

El sistema cuenta con autenticación mediante JWT y acceso para empleados.

## 2. Tecnologías utilizadas

| Tecnología | Versión |
|---|---|
| Java | 21 |
| Spring Boot | 4.2.0 |
| Maven | Wrapper incluido |
| PostgreSQL | 17 |
| Angular | 22 |
| Node.js | 24 |
| TypeScript | Incluido con Angular |

## 3. Estructura del proyecto

- `backend/`: API REST desarrollada con Spring Boot.
- `frontend/`: interfaz web desarrollada con Angular.
- `database/`: scripts SQL para creación y carga de datos.
- `docs/`: documentación técnica y guía de pruebas.
- `compose.yaml`: configuración de PostgreSQL mediante Docker Compose.

## 4. Configuración de la base de datos

Se requiere PostgreSQL 17.

### Opción A. PostgreSQL mediante Docker

Desde la carpeta principal del proyecto, ejecutar:

```powershell
$env:POSTGRES_PASSWORD="TU_CONTRASENA_LOCAL"
docker compose up -d
```

Esta configuración crea una base de datos llamada `renta_vehiculos` y utiliza el puerto `5434` del equipo.

### Opción B. PostgreSQL instalado localmente

También se puede utilizar una instalación local de PostgreSQL 17. En ese caso, configurar la dirección, puerto, nombre de base de datos, usuario y contraseña correspondientes.

Los scripts SQL se encuentran en la carpeta `database/`:

- `ddl.sql`: creación de tablas y estructura de la base de datos.
- `dml.sql`: inserción de datos iniciales.

### Variables de entorno del backend

Configurar las siguientes variables:

- `DB_URL`: dirección de conexión a PostgreSQL.
- `DB_USERNAME`: usuario de PostgreSQL.
- `DB_PASSWORD`: contraseña de PostgreSQL.
- `JWT_SECRET`: clave secre
