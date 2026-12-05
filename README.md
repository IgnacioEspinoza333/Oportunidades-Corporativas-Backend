# Oportunidades Corporativas

Aplicación móvil Android con un backend propio, hecha para la asignatura Desarrollo de Aplicaciones Móviles (DSY1105).
Sirve para gestionar oportunidades comerciales que nacen de eventos corporativos, con dos perfiles: **Ejecutivo** y **Supervisor**.

## Estructura del repositorio

| Carpeta | Contenido |
|---|---|
| `AppProyecto/` | App Android (Kotlin + Jetpack Compose, arquitectura MVVM) |
| `backend-oportunidades/` | Microservicio REST con Spring Boot y Kotlin |
| `postman/` | Colección de Postman usada para probar los endpoints |

## Tecnologías

- **App:** Kotlin, Jetpack Compose, Navigation Compose, Retrofit + Gson, Room (solo para las fotos de evidencia), JUnit 4, MockK, Kover.
- **Backend:** Spring Boot 4.2.0, Kotlin, Java 21, Spring Data JPA, Validation, base de datos MySQL (XAMPP).
- **API externa:** feriados de Chile (Nager.Date), consumida desde la app.

## Cómo ejecutar

Primero la base de datos, luego el backend y por último la app.

### 1. Base de datos (MySQL con XAMPP)

1. Abrir el panel de XAMPP e iniciar **MySQL** (y **Apache**, si se quiere usar phpMyAdmin).
2. Abrir `http://localhost/phpmyadmin` y crear una base de datos vacía llamada `oportunidades`, con cotejamiento `utf8mb4_general_ci`.
3. La conexión está en `backend-oportunidades/src/main/resources/application.properties`:
   - URL: `jdbc:mysql://localhost:3306/oportunidades`
   - Usuario: `root`
   - Contraseña: vacía (si el `root` de XAMPP tiene contraseña, escribirla en `spring.datasource.password`).

Las tablas se crean solas al iniciar el backend, con sus claves foráneas, y los datos de ejemplo se cargan solo si la base está vacía.
Para revisar los datos, usar la base `oportunidades` en phpMyAdmin.

### 2. Backend

1. Con MySQL ya iniciado, abrir la carpeta `backend-oportunidades` en IntelliJ (requiere Java 21).
2. Ejecutar `BackendOportunidadesApplication.kt`, o desde la terminal: `./gradlew bootRun`.
3. Debe aparecer `Started BackendOportunidadesApplication` en la consola. El servidor queda en `http://localhost:8080`.

Si aparece un error de puerto en uso, hay otra copia del backend abierta: detenerla antes de volver a ejecutar.

### 3. App Android

1. Abrir la carpeta `AppProyecto` en Android Studio y esperar el Gradle Sync.
2. Iniciar un emulador y ejecutar el módulo `app`.

La dirección del backend está en `ApiConfig.kt`:

- Emulador: `http://10.0.2.2:8080/` (ya configurada).
- Teléfono físico: reemplazar por la IP del computador en la red WiFi, por ejemplo `http://192.168.1.50:8080/`.

### Usuarios de ejemplo

| Perfil | Correo | Contraseña |
|---|---|---|
| Ejecutivo | `ana.ejecutiva@ejemplo.cl` | `Ana12345` |
| Supervisor | `sofia.supervisora@ejemplo.cl` | `Sofia1234` |

## Backend: endpoints principales

Todas las rutas, salvo el login, reciben el encabezado `X-Usuario-Id` con el id del usuario que inició sesión.

| Recurso | Ruta base |
|---|---|
| Acceso | `/api/auth/login`, `/api/auth/me` |
| Organizaciones | `/api/organizaciones` |
| Contactos | `/api/organizaciones/{id}/contactos`, `/api/contactos/{id}` |
| Eventos | `/api/eventos` |
| Oportunidades | `/api/oportunidades` (incluye `PATCH /{id}/estado` y `PATCH /{id}/responsable`) |
| Seguimientos | `/api/oportunidades/{id}/seguimientos`, `/api/seguimientos/pendientes` |

Los permisos por perfil y las validaciones se aplican en el backend. Los errores se devuelven con un mensaje y su código HTTP (400, 401, 403, 404, 409).

## Pruebas unitarias

Se ejecutan sin emulador ni backend (usan MockK).

- Ejecutar todas: `./gradlew testDebugUnitTest` dentro de `AppProyecto`.
- Reporte de resultados: `AppProyecto/app/build/reports/tests/testDebugUnitTest/index.html`
- Cobertura con Kover: `./gradlew koverHtmlReport` y abrir `AppProyecto/app/build/reports/kover/html/index.html`

La cobertura se mide sobre `util`, `data.repository` y los ViewModels.

La prueba del backend (`./gradlew test` dentro de `backend-oportunidades`) necesita MySQL iniciado, porque usa la misma base.

## Pruebas del backend con Postman

En la carpeta `postman/` hay una colección con pruebas organizadas por usuario (ejecutivo y supervisor).
Se usó para comprobar los endpoints, los permisos y las validaciones antes de conectar la app.