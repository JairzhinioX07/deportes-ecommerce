# Aplicación móvil Android con Capacitor 8
Desde `frontend`: `npm install`, `npm run build`, `npm run android:add` (una sola vez), `npm run cap:sync` y `npm run android:open`.
Con emulador o dispositivo conectado: `npm run android:run`.
En dispositivo físico, definir `VITE_API_URL` con la IP LAN del computador; localhost apunta al teléfono. Usar HTTPS en producción.
Este ZIP contiene la configuración Capacitor. El proyecto nativo android/ y el APK se generan localmente y no se consideran probados hasta ejecutarlos en Android Studio.
