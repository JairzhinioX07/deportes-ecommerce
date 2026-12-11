# Evidencia 7 — GA7-220501096-AA2-EV02

Módulo web de clientes: formulario HTML, Servlet 6, JSP/JSTL, JDBC y PostgreSQL 16 (WAR para Tomcat 10.1).

## Contenido
- `deportes-web/`: proyecto Maven (WAR) con `ClienteServlet`, `registro.html`, `lista.jsp`, `confirmacion.jsp` y la capa JDBC.
- `documento/`: documento Word de la evidencia.

## Ejecución
Crear `deportes_db`, ejecutar `schema.sql`, configurar `DB_URL`, `DB_USER` y `DB_PASSWORD`, ejecutar `mvn clean verify` y desplegar `target/deportes-web.war` en Tomcat 10.1. Abrir `http://localhost:8080/deportes-web/registro.html`.

## Verificación realizada (10/12/2026, entorno Linux)
- Compilación sin errores con JDK 21 y la API de Servlet 6 de Tomcat 10.1.
- `ClienteServlet` probado contra PostgreSQL 16: POST válido (guarda y reenvía a `confirmacion.jsp`), correo repetido (409), datos incompletos (400) y GET (reenvía a `lista.jsp`).
- No se certifican el WAR con Maven, el despliegue en Tomcat ni el renderizado de los JSP con JSTL.

Rama: `feature/web-clientes`.
