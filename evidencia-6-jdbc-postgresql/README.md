# Evidencia 6 — GA7-220501096-AA2-EV01

Módulo de clientes con Java 21, JDBC y PostgreSQL 16.

## Código publicado
El proyecto completo se encuentra en `deportes-ecommerce/`: modelo `Cliente`, DAO CRUD, conexión por variables de entorno, hash PBKDF2, programa `PruebaClienteDao`, script `schema.sql` y POM Maven.

## Configuración
1. Crear la base de datos `deportes_db` en PostgreSQL 16 y ejecutar `schema.sql`.
2. Configurar `DB_URL`, `DB_USER` y `DB_PASSWORD`.
3. Desde la carpeta del proyecto ejecutar `mvn clean package`.
4. Ejecutar `co.edu.sena.deportes.app.PruebaClienteDao` con el classpath de dependencias.

## Verificación realizada en este entorno
- Los fuentes Java compilaron con `javac --release 21`.
- No fue posible ejecutar Maven porque no está instalado en el entorno.
- La ejecución CRUD no se certifica: no hay instancia PostgreSQL ni controlador JDBC disponible en el entorno de prueba.
- Las capturas de CRUD deben tomarse después de ejecutar la aplicación contra PostgreSQL real.

Rama: `feature/jdbc-clientes`.
