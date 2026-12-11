import { useState } from 'react';

const API = import.meta.env.VITE_API_URL ?? 'http://localhost:8080';
const FORMULARIO_INICIAL = {
  nombres: '', apellidos: '', correo: '', contrasena: '', tokenTarjeta: '',
};

/** Formulario de registro de clientes (consume POST /api/clientes). */
export default function RegistroCliente() {
  const [datos, setDatos] = useState(FORMULARIO_INICIAL);
  const [mensaje, setMensaje] = useState(null);
  const [enviando, setEnviando] = useState(false);

  // Actualiza el campo que cambió sin perder los demás
  const manejarCambio = (e) =>
    setDatos({ ...datos, [e.target.name]: e.target.value });

  const manejarEnvio = async (e) => {
    e.preventDefault();
    setEnviando(true);
    try {
      const respuesta = await fetch(`${API}/api/clientes`, {
        method: 'POST',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify(datos),
      });
      const cuerpo = await respuesta.json();
      if (!respuesta.ok) throw new Error(cuerpo.message ?? 'Error al registrar');
      setMensaje({ tipo: 'ok', texto: cuerpo.mensaje });
      setDatos(FORMULARIO_INICIAL);
    } catch (error) {
      setMensaje({ tipo: 'error', texto: error.message });
    } finally {
      setEnviando(false);
    }
  };

  return (
    <form onSubmit={manejarEnvio} className="form-registro">
      <h2>Crear cuenta</h2>
      {['nombres', 'apellidos', 'correo', 'contrasena'].map((campo) => (
        <input
          key={campo}
          name={campo}
          type={campo === 'contrasena' ? 'password' : 'text'}
          placeholder={campo}
          value={datos[campo]}
          onChange={manejarCambio}
          required
        />
      ))}
      {/* Aquí el SDK de la pasarela de pagos devuelve tokenTarjeta */}
      <input name="tokenTarjeta" placeholder="Token de tarjeta"
             value={datos.tokenTarjeta} onChange={manejarCambio} required />
      <button type="submit" disabled={enviando}>
        {enviando ? 'Enviando…' : 'Registrarme'}
      </button>
      {mensaje && <p role="status" className={mensaje.tipo}>{mensaje.texto}</p>}
    </form>
  );
}
