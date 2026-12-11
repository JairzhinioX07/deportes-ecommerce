# Evidencia 6 — GA7-220501096-AA2-EV01

Módulo de clientes con Java 21, JDBC y PostgreSQL 16.

## Contenido
- `deportes-ecommerce/`: modelo `Cliente`, DAO CRUD, conexión por variables de entorno, hash PBKDF2, `PruebaClienteDao`, `schema.sql` y POM Maven.
- `documento/`: documento Word de la evidencia.

## Ejecución
1. Crear la base `deportes_db` en PostgreSQL 16 y ejecutar `schema.sql`.
2. Configurar `DB_URL`, `DB_USER` y `DB_PASSWORD`.
3. Desde `deportes-ecommerce`: `mvn clean package` y ejecutar `co.edu.sena.deportes.app.PruebaClienteDao` con el classpath de dependencias.

## Verificación realizada (10/12/2026, entorno Linux)
- Compilación con `javac --release 21 -Xlint:all`: sin errores ni advertencias.
- `schema.sql` ejecutado en PostgreSQL 16 (repetible).
- `PruebaClienteDao` ejecutó el CRUD completo contra la base real (insertar, consultar, actualizar, listar y eliminar).
- No se ejecutó `mvn clean package` (sin acceso a Maven Central); se usó el controlador JDBC 42.7.2.
- Las capturas de consola y pgAdmin deben tomarse en Windows 11.

Rama: `feature/jdbc-clientes`.
