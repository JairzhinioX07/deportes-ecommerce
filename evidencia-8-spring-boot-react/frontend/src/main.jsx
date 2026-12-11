import { StrictMode } from 'react';
import { createRoot } from 'react-dom/client';
import RegistroCliente from './RegistroCliente.jsx';

// Punto de entrada de la aplicación: monta el formulario de registro.
createRoot(document.getElementById('root')).render(
  <StrictMode>
    <RegistroCliente />
  </StrictMode>,
);
