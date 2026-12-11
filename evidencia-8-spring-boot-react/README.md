# Evidencia 8 — GA7-220501096-AA3-EV01

Módulo de registro y verificación de clientes con API Spring Boot 3.5, Java 21, PostgreSQL y frontend React/Vite. La configuración de empaquetado móvil se prepara con Capacitor 8.

## Código publicado
- Backend: controlador REST, DTO validado, servicio, repositorio JPA, entidad, correo SMTP y pruebas JUnit/Mockito.
- Frontend: formulario React, punto de entrada, estilos responsivos y configuración Vite.
- Móvil: dependencias y configuración Capacitor, con guía de preparación Android.

## Ejecución
Backend: `cd backend && mvn test && mvn spring-boot:run`.
Frontend: `cd frontend && npm install && npm run dev`.
Móvil: desde `frontend`, ejecutar `npm run build`, `npm run android:add` (una sola vez), `npm run cap:sync`; abrir con Android Studio.

Configurar PostgreSQL, `DB_URL`, `DB_USER`, `DB_PASSWORD`, SMTP válido (`MAIL_HOST`, `MAIL_PORT`, `MAIL_USER`, `MAIL_PASSWORD`), `FRONTEND_URL`, `BACKEND_URL` y `VITE_API_URL`.

## Limitaciones que deben mantenerse explícitas
- `smtp.example.com` es un valor de ejemplo: el envío real requiere credenciales SMTP válidas.
- `tokenTarjeta` es un campo de demostración; no hay SDK de pasarela real ni tokenización certificada.
- Capacitor está configurado, pero no se afirma que exista un APK ni un proyecto Android generado hasta ejecutar los comandos en Android Studio.
- Las pruebas Maven, la conexión a PostgreSQL, el envío SMTP y la prueba Android aún requieren ejecución en un equipo configurado. No se deben insertar capturas simuladas como evidencia.

Rama: `feature/registro-cliente`.
