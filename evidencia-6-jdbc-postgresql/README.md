# Evidencia 6 — GA7-220501096-AA2-EV01

**Codificación de módulos del software: módulo de clientes con Java, JDBC y PostgreSQL.**

## Contenido del ZIP revisado

- `schema.sql`: tabla `clientes` con correo único y hash de contraseña.
- `pom.xml`: dependencia PostgreSQL JDBC 42.7.4 y configuración Java 21.
- `Cliente.java`: entidad del módulo.
- `ClienteDao.java`: operaciones CRUD con `PreparedStatement`.
- `ConexionBd.java`: conexión mediante variables de entorno.
- `SeguridadClave.java`: hash PBKDF2-HMAC-SHA256 con sal aleatoria.
- `PruebaClienteDao.java`: prueba manual de inserción, consulta, actualización, listado y eliminación.

## Configuración

1. Crear la base de datos `deportes_db` en PostgreSQL 16.
2. Ejecutar `schema.sql`.
3. Configurar `DB_URL`, `DB_USER` y `DB_PASSWORD`.
4. Compilar y ejecutar con JDK 21 y Maven.

## Observaciones de revisión

- El ZIP contiene los archivos fuente indicados en el documento.
- El POM corregido declara explícitamente `maven-compiler-plugin` 3.13.0 y `<release>21</release>`, además de codificación UTF-8. La compilación de los fuentes se verificó con `javac --release 21`; Maven no está instalado en el entorno de revisión, por lo que aún falta ejecutar `mvn clean package` en un equipo con Maven.
- La ejecución real del CRUD requiere una instancia PostgreSQL y credenciales válidas. No se certifica aquí una prueba contra una base de datos real.
- La figura de GitHub y las capturas de ejecución del documento deben reemplazarse por capturas auténticas tomadas en el equipo del aprendiz.

## Estado

Este directorio documenta la evidencia. El ZIP fuente original fue revisado, pero los archivos Java individuales todavía deben incorporarse a esta rama para que el repositorio contenga el proyecto completo.
