# Evidencia 8 — GA7-220501096-AA3-EV01

Registro y verificación de clientes: API Spring Boot 3.5 (Java 21, JPA, PostgreSQL, SMTP), frontend React/Vite y configuración Capacitor 8 para Android.

## Contenido
- `backend/`, `frontend/`, `LEEME.txt`, `.gitignore` y `documento/` (documento Word).

## Ejecución
- Backend: `cd backend && mvn test && mvn spring-boot:run`.
- Frontend: `cd frontend && npm install && npm run dev`.
- Móvil: en `frontend`, `npm run build`, `npm run android:add` (una vez), `npm run cap:sync` y abrir con Android Studio.
- Configurar `DB_URL`, `DB_USER`, `DB_PASSWORD`, SMTP válido (`MAIL_HOST`, `MAIL_PORT`, `MAIL_USER`, `MAIL_PASSWORD`), `FRONTEND_URL`, `BACKEND_URL` y `VITE_API_URL`.

## Verificación realizada (10/12/2026, entorno Linux)
- `npm install`, `npm run build` y `npx cap add android` / `cap sync android`: correctos.
- No se pudo ejecutar `mvn test` ni el backend (sin acceso a Maven Central). Tampoco se probó PostgreSQL con el backend, el envío SMTP real ni la generación de un APK.

## Limitaciones
- `smtp.example.com` es un valor de ejemplo: el envío real requiere credenciales SMTP válidas.
- `tokenTarjeta` es un campo de demostración; no hay pasarela de pagos real.

Rama: `feature/registro-cliente`.
