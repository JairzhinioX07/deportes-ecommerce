# Evidencia 7 — GA7-220501096-AA2-EV02

Módulo web de registro y consulta de clientes con Java 21, Jakarta Servlet 6, JSP/JSTL, JDBC y PostgreSQL 16.

## Estructura
El proyecto Maven está en `deportes-web/` y genera un WAR para Apache Tomcat 10.1.

## Requisitos
- JDK 21
- Apache Maven 3.9+
- PostgreSQL 16
- Apache Tomcat 10.1

## Ejecución
1. Crear la base de datos `deportes_db`.
2. Conectarse a ella y ejecutar `schema.sql`.
3. Configurar `DB_URL`, `DB_USER` y `DB_PASSWORD`.
4. Desde `deportes-web`, ejecutar `mvn clean verify`.
5. Copiar `target/deportes-web.war` a `$CATALINA_HOME/webapps/` e iniciar Tomcat.
6. Abrir `http://localhost:8080/deportes-web/registro.html`.

## Rutas
- `GET /clientes`: consulta y presenta la lista.
- `POST /clientes`: valida e inserta el cliente.
- `GET /registro.html`: muestra el formulario.

## Alcance de pruebas
Los casos CRUD contra PostgreSQL y el despliegue en Tomcat requieren ejecutar el proyecto en un equipo con esos servicios configurados. No se registran como ejecutados por el solo hecho de publicar el código.

## Rama
`feature/web-clientes`.
