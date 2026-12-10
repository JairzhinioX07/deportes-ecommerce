# Evidencia 8 — GA7-220501096-AA3-EV01

**Codificación de módulos stand-alone, web y móvil: registro y verificación de clientes.**

## Contenido del ZIP revisado

- Backend Spring Boot 3.5.0 con Java 21.
- API REST `POST /api/clientes` y `GET /api/clientes/verificar?token=`.
- Capas de controlador, servicio, repositorio, entidad y DTO.
- PostgreSQL mediante Spring Data JPA.
- Contraseña con BCrypt y token de verificación generado con UUID.
- Envío de correo mediante Spring Mail.
- Pruebas unitarias con JUnit 5 y Mockito.
- Frontend React + Vite con formulario de registro.

## Configuración y ejecución

Backend:
```bash
cd backend
mvn test
mvn spring-boot:run
```

Frontend:
```bash
cd frontend
npm install
npm run dev
```

Configurar las variables `DB_URL`, `DB_USER`, `DB_PASSWORD`, `MAIL_HOST`, `MAIL_USER`, `MAIL_PASSWORD`, `FRONTEND_URL` y `BACKEND_URL`.

## Observaciones importantes

- En `application.properties`, el valor predeterminado `smtp.example.com` es de ejemplo; el envío real exige configurar un servidor SMTP válido.
- El campo `tokenTarjeta` del frontend se captura como texto. El código no integra un SDK real de pasarela de pagos ni demuestra la tokenización; debe describirse como dato de demostración o completarse con la integración autorizada del proveedor.
- El documento menciona Capacitor y uso móvil, pero el ZIP no contiene `@capacitor/core`, configuración de Capacitor ni plataformas Android/iOS. Por tanto, el ZIP demuestra el cliente web React, no una app móvil empaquetada.
- Las pruebas unitarias incluidas prueban el servicio con repositorio y correo simulados; no equivalen a una prueba integral con PostgreSQL, SMTP y navegador.
- Las figuras de consola, navegador y pgAdmin son espacios para insertar capturas reales. No deben presentarse como resultados ejecutados hasta obtenerlas.

## Estado

El ZIP original fue revisado y su estructura coincide en lo esencial con la tabla de contenido del documento. Los archivos fuente individuales todavía deben incorporarse a esta rama para que el repositorio contenga el proyecto completo.
