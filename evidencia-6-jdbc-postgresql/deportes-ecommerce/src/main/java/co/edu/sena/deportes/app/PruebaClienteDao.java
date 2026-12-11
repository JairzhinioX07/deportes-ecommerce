package co.edu.sena.deportes.app;
import co.edu.sena.deportes.dao.ClienteDao;import co.edu.sena.deportes.modelo.Cliente;import co.edu.sena.deportes.util.SeguridadClave;
/** Programa manual para probar el ciclo CRUD con PostgreSQL activo. */
public class PruebaClienteDao {
 public static void main(String[] args)throws Exception{
  ClienteDao dao=new ClienteDao();String correo="prueba."+System.currentTimeMillis()+"@correo.test";
  Cliente nuevo=new Cliente("Laura","Gómez",correo,"3001234567",SeguridadClave.generarHash("Clave#2026"));
  long id=dao.insertar(nuevo);System.out.println("1. Insertado id="+id);
  System.out.println("2. Consultado="+dao.consultarPorId(id).orElseThrow());
  Cliente editado=dao.consultarPorId(id).orElseThrow();editado.setTelefono("3109876543");editado.setCorreoVerificado(true);
  System.out.println("3. Actualizado="+dao.actualizar(editado));
  System.out.println("4. Listado total="+dao.listar().size());
  System.out.println("5. Eliminado="+dao.eliminar(id));
 }
}
