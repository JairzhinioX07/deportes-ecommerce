import { useState } from 'react';
const API = import.meta.env.VITE_API_URL ?? 'http://localhost:8080';
const INICIAL = { nombres: '', apellidos: '', correo: '', contrasena: '', tokenTarjeta: '' };
export default function RegistroCliente() {
 const [datos,setDatos]=useState(INICIAL),[mensaje,setMensaje]=useState(null),[enviando,setEnviando]=useState(false);
 const cambiar=e=>setDatos({...datos,[e.target.name]:e.target.value});
 async function enviar(e){
  e.preventDefault();setEnviando(true);setMensaje(null);
  try{
   const r=await fetch(`${API}/api/clientes`,{method:'POST',headers:{'Content-Type':'application/json'},body:JSON.stringify(datos)});
   const cuerpo=await r.json().catch(()=>({}));
   if(!r.ok)throw new Error(cuerpo.message||cuerpo.detail||'No fue posible registrar el cliente');
   setMensaje({tipo:'ok',texto:cuerpo.mensaje||'Registro recibido. Revise su correo.'});setDatos(INICIAL);
  }catch(err){setMensaje({tipo:'error',texto:err.message});}finally{setEnviando(false);}
 }
 return <main className="panel"><p className="marca">TIENDA DEPORTIVA</p><h1>Crear cuenta</h1><p className="intro">Registra tus datos para continuar.</p>
 <form onSubmit={enviar} className="form-registro">
 <label>Nombres<input name="nombres" value={datos.nombres} onChange={cambiar} maxLength="80" required /></label>
 <label>Apellidos<input name="apellidos" value={datos.apellidos} onChange={cambiar} maxLength="80" required /></label>
 <label>Correo electrónico<input type="email" name="correo" value={datos.correo} onChange={cambiar} required /></label>
 <label>Contraseña<input type="password" name="contrasena" value={datos.contrasena} onChange={cambiar} minLength="8" maxLength="72" required /></label>
 <label>Token de tarjeta de prueba<input name="tokenTarjeta" value={datos.tokenTarjeta} onChange={cambiar} placeholder="Token entregado por pasarela" required /></label>
 <button type="submit" disabled={enviando}>{enviando?'Enviando…':'Registrarme'}</button>
 </form>{mensaje&&<p role="status" className={mensaje.tipo}>{mensaje.texto}</p>}
 <small>La tarjeta se representa mediante un token de demostración; no ingreses números de tarjeta reales.</small></main>;
}
