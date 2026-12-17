Sistema de Renta de Vehículos

1. Descripción del proyecto

Sistema web para administrar la renta de vehículos de una empresa. Permite gestionar clientes, vehículos, categorías, rentas, devoluciones y consultar reportes generales.

El sistema cuenta con autenticación mediante JWT y acceso para empleados.

2. Tecnologías utilizadas

Tecnología

Versión

Java

21

Spring Boot

4.2.0

Maven

Wrapper incluido

PostgreSQL

17

Angular

22

Node.js

24

TypeScript

Incluido con Angular

3. Estructura del proyecto

backend/: API REST desarrollada con Spring Boot.

frontend/: interfaz web desarrollada con Angular.

database/: scripts SQL para creación y carga de datos.

docs/: documentación técnica y guía de pruebas.

compose.yaml: configuración de PostgreSQL mediante Docker Compose.

4. Configuración de la base de datos

Se requiere PostgreSQL 17.

Opción A. PostgreSQL mediante Docker

Desde la carpeta principal del proyecto, ejecutar en PowerShell:

$env:POSTGRES_PASSWORD="TU_CONTRASENA_LOCAL"
docker compose up -d

Esta configuración crea una base de datos llamada renta_vehiculos y utiliza el puerto 5434 del equipo.

Opción B. PostgreSQL instalado localmente

También se puede utilizar una instalación local de PostgreSQL 17. En ese caso, configurar la dirección, puerto, nombre de base de datos, usuario y contraseña correspondientes.

Los scripts SQL se encuentran en la carpeta database/:

ddl.sql: creación de tablas y estructura de la base de datos.

dml.sql: inserción de datos iniciales.

Ejecutar primero el archivo ddl.sql y posteriormente dml.sql.

Variables de entorno del backend

Configurar las siguientes variables de entorno:

DB_URL: dirección de conexión a PostgreSQL.

DB_USERNAME: usuario de PostgreSQL.

DB_PASSWORD: contraseña de PostgreSQL.

JWT_SECRET: clave secreta utilizada para firmar los tokens JWT.

Los valores deben corresponder a la configuración de la base de datos utilizada.

5. Ejecución del backend

Se requiere Java 21.

Abrir una terminal en la carpeta backend/ y ejecutar:

.\mvnw.cmd spring-boot:run

El backend estará disponible en:

http://localhost:8080

6. Ejecución del frontend

Se requiere Node.js 24.

Abrir otra terminal en la carpeta frontend/ y ejecutar:

npm install
npm start

También se puede iniciar con:

ng serve

La aplicación estará disponible en:

http://localhost:4200

7. Funcionalidades principales

Inicio de sesión mediante autenticación JWT.

Gestión de clientes.

Gestión de vehículos.

Consulta de categorías.

Registro y consulta de rentas.

Devolución de vehículos.

Actualización del estado de los vehículos.

Consulta de reportes generales.

8. Reglas de negocio

Solo los empleados autenticados pueden acceder a las funcionalidades protegidas.

Un vehículo debe estar disponible para poder registrarse en una renta.

No se permite rentar vehículos con problemas mecánicos.

Al registrar una renta, el vehículo cambia a estado RENTADO.

Al realizar una devolución, la renta cambia a estado FINALIZADA.

Después de una devolución, el vehículo puede quedar DISPONIBLE o en MANTENIMIENTO, según su condición.

La fecha estimada de devolución debe ser posterior a la fecha de inicio de la renta.

9. Seguridad

La aplicación utiliza Spring Security y JSON Web Tokens (JWT) para la autenticación y autorización.

Las contraseñas se almacenan utilizando BCrypt y los endpoints protegidos requieren un token de autenticación válido.

10. Documentación

En la carpeta docs/ se encuentran:

documentacion-tecnica.md: descripción técnica, arquitectura, diagramas y reglas de negocio.

guia-pruebas.md: instrucciones para realizar pruebas funcionales del sistema.

11. Compilación

Para verificar la compilación del backend:

cd backend
.\mvnw.cmd clean compile

Para verificar la compilación del frontend:

cd frontend
npm run build

12. Consideraciones

Es necesario tener configurada la conexión a PostgreSQL antes de iniciar el backend.

El backend y el frontend deben ejecutarse por separado.

Las credenciales y claves secretas deben configurarse localmente y no publicarse en el repositorio.
