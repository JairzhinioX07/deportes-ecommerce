import { StrictMode } from 'react';
import { createRoot } from 'react-dom/client';
import RegistroCliente from './RegistroCliente.jsx';
import './styles.css';

createRoot(document.getElementById('root')).render(
  <StrictMode>
    <RegistroCliente />
  </StrictMode>,
);
