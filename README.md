# Barbería SaaS

Plataforma full-stack para una barbería premium con soporte multi-barbero, gestión de horarios y reservas inteligentes.

## Estado actual

**Fase 1 completada:** backend base con Java 21, Spring Boot 3, PostgreSQL, Flyway, entidades JPA, restricciones de integridad y datos semilla.

## Requisitos locales

- JDK 21
- Maven 3.9+ o el Maven Wrapper incluido
- PostgreSQL 17
- Base de datos local: `barberia_db`

## Configuración con PostgreSQL local

1. Crea la base de datos en pgAdmin 4:

   ```text
   barberia_db
   ```

2. Copia el archivo de ejemplo de variables de entorno:

   ```powershell
   Copy-Item .env.example .env
   ```

3. Edita `.env` y coloca tu contraseña local de PostgreSQL:

   ```properties
   DB_HOST=localhost
   DB_PORT=5432
   DB_NAME=barberia_db
   DB_USERNAME=postgres
   DB_PASSWORD=tu_password_local
   ```

4. Verifica que la terminal use JDK 21:

   ```powershell
   java -version
   ```

   Si sigue mostrando Java 17, configura `JAVA_HOME` en la sesión actual:

   ```powershell
   $env:JAVA_HOME = "C:\Program Files\Eclipse Adoptium\jdk-21.0.13.10002-hotspot"
   $env:Path = "$env:JAVA_HOME\bin;$env:Path"
   ```

5. Compila el backend:

   ```powershell
   cd backend
   .\mvnw.cmd test-compile
   ```

6. Ejecuta el backend:

   ```powershell
   .\mvnw.cmd spring-boot:run
   ```

Flyway creará automáticamente el esquema, las restricciones y los datos semilla en `barberia_db`.

## URLs

- Health: http://localhost:8080/actuator/health
- Swagger UI: http://localhost:8080/swagger-ui.html
- OpenAPI JSON: http://localhost:8080/v3/api-docs

## Usuarios demo

Las contraseñas se almacenan únicamente como hashes BCrypt.

| Usuario  | Rol    | Contraseña        |
|----------|--------|-------------------|
| `admin`  | ADMIN  | `AdminDemo123!`   |
| `mateo`  | BARBER | `BarberDemo123!`  |
| `julian` | BARBER | `BarberDemo123!`  |
| `adrian` | BARBER | `BarberDemo123!`  |

## Datos semilla

La migración inicial crea:

- Barbería: **Barbería Ónix**
- 3 barberos con especialidades
- 5 servicios con duración y precio
- Jornadas laborales por barbero
- Usuario administrador demo
- Usuarios demo para cada barbero

## Docker opcional

El desarrollo actual usa PostgreSQL local con pgAdmin. Los archivos Docker quedan listos para despliegue o entornos donde prefieras contenedores.

```powershell
Copy-Item .env.example .env
docker compose up --build
```

Esto levanta:

- PostgreSQL 17
- Backend Spring Boot

No ejecuta ni modifica tu PostgreSQL local.

## Stack de la Fase 1

- Java 21
- Spring Boot 3.5.16
- Maven Wrapper 3.9.10
- Spring Data JPA / Hibernate
- PostgreSQL 17
- Flyway 11
- Jakarta Bean Validation
- SpringDoc OpenAPI
- Lombok únicamente para reducir boilerplate de entidades JPA

## Estructura del backend

```text
backend/src/main/java/com/barberia/
├── config/
├── domain/
├── dto/
├── exception/
└── repository/
```

Las migraciones están en:

```text
backend/src/main/resources/db/migration/
```

## Siguiente fase

**Fase 2:** endpoints públicos, cálculo real de disponibilidad, reserva por código, consulta/cancelación y validación transaccional contra solapamientos con respuesta HTTP 409.
