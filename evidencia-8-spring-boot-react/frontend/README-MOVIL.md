# Aplicación móvil Android con Capacitor 8

La interfaz React se empaqueta como aplicación Android mediante Capacitor. La salida de Vite (dist/) es el contenido web que Capacitor copia al proyecto nativo.

## Requisitos
- Node.js 20.19+ o 22.12+.
- Android Studio y Android SDK instalados.
- JDK compatible con la versión de Android Gradle Plugin instalada por Capacitor.

## Preparación inicial
Desde esta carpeta (frontend):

```bash
npm install
npm run build
npm run android:add
npm run cap:sync
npm run android:open
```

android:add genera el directorio nativo android/ una sola vez. Después de modificar React, ejecutar npm run build y npm run cap:sync para copiar la nueva versión al proyecto Android.

## Ejecutar en dispositivo o emulador
Con un emulador iniciado o un dispositivo Android conectado y depuración USB habilitada:

```bash
npm run android:run
```

## Comunicación con el backend
En desarrollo, VITE_API_URL puede apuntar a http://localhost:8080 en el navegador del equipo. En un dispositivo Android físico, localhost es el teléfono, no el computador. Definir VITE_API_URL con la IP LAN del computador, por ejemplo http://192.168.1.20:8080, antes de npm run build.

Para producción, publicar el backend con HTTPS y configurar VITE_API_URL con su URL pública. No habilitar tráfico HTTP en claro como solución de producción.

## Alcance
El repositorio incluye la configuración de Capacitor y scripts para generar/sincronizar Android. El directorio nativo android/ se genera localmente con npm run android:add tras instalar dependencias; no se debe afirmar que existe un APK firmado hasta compilarlo y probarlo desde Android Studio.
