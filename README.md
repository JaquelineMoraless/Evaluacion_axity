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
- `database/`: scripts de creación y carga de datos.
- `docs/`: documentación técnica.

## 4. Configuración de la base de datos

Se requiere PostgreSQL 17.

Crear una base de datos y ejecutar los scripts SQL incluidos en la carpeta `database`.

Configurar las siguientes variables de entorno para el backend:

- `DB_URL`: dirección de conexión a PostgreSQL.
- `DB_USERNAME`: usuario de PostgreSQL.
- `DB_PASSWORD`: contraseña de PostgreSQL.
- `JWT_SECRET`: clave secreta para generar y validar tokens.

Para iniciar PostgreSQL mediante Docker Compose desde la carpeta principal:

```powershell
$env:POSTGRES_PASSWORD="TU_CONTRASENA_LOCAL"
docker compose up -d

## 5. Ejecución del backend

Abrir una terminal dentro de la carpeta `backend`.

Configurar las variables de entorno y ejecutar:

```powershell
$env:DB_URL="jdbc:postgresql://localhost:5434/renta_vehiculos"
$env:DB_USERNAME="postgres"
$env:DB_PASSWORD="TU_CONTRASENA_LOCAL"
$env:JWT_SECRET="TU_CLAVE_SECRETA"
.\mvnw.cmd spring-boot:run
```

El backend estará disponible en:

`http://localhost:8080`

## 6. Ejecución del frontend

Abrir otra terminal dentro de `frontend` y ejecutar:

```powershell
npm install
ng serve -o
```

La aplicación estará disponible en:

`http://localhost:4200`

## 7. Funcionalidades principales

- Inicio de sesión de empleados.
- Autenticación mediante JWT.
- Consulta, registro y eliminación de vehículos.
- Registro y consulta de clientes.
- Registro de rentas.
- Control de disponibilidad de vehículos.
- Registro de devoluciones.
- Consulta de reportes generales.

## 8. Reglas de negocio

- Un vehículo rentado no puede asignarse a otra renta activa.
- Solo los vehículos disponibles y sin problemas mecánicos pueden rentarse.
- La fecha de devolución prevista debe ser igual o posterior a la fecha de inicio.
- Al registrar una devolución, la renta cambia a estado FINALIZADA.
- Si el vehículo no presenta problemas mecánicos, vuelve a estar DISPONIBLE.

## 9. Seguridad

El acceso a los endpoints protegidos requiere un token JWT válido. El sistema utiliza el rol EMPLOYEE para los empleados autorizados.

Las contraseñas y claves secretas deben configurarse mediante variables de entorno y no deben publicarse en el repositorio.

## 10. Pruebas y limitaciones

Se realizaron pruebas manuales de inicio de sesión, consulta y registro de vehículos, consulta y registro de clientes, registro de rentas y devolución de vehículos.

La ejecución de pruebas automatizadas y las pruebas adicionales de integración quedan pendientes de documentar.

## 11. Estado del proyecto

Proyecto desarrollado con fines de evaluación técnica y demostración de una aplicación web de renta de vehículos.

## 12. Documentación adicional

- [Documentación técnica](docs/documentacion-tecnica.md)
- [Guía de instalación y pruebas](docs/guia-pruebas.md)
