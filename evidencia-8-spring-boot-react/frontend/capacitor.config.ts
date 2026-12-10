import type { CapacitorConfig } from '@capacitor/cli';

const config: CapacitorConfig = {
  appId: 'co.edu.sena.deportes',
  appName: 'Tienda Deportiva',
  webDir: 'dist',
  android: {
    backgroundColor: '#ffffff',
    allowMixedContent: false
  }
};

export default config;
