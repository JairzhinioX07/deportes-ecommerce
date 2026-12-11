package co.edu.sena.deportes.app;

import co.edu.sena.deportes.dao.ClienteDao;
import co.edu.sena.deportes.modelo.Cliente;
import co.edu.sena.deportes.util.SeguridadClave;
import java.sql.SQLException;

/** Programa de prueba del CRUD de clientes (ejecutar con PostgreSQL activo). */
public class PruebaClienteDao {

    public static void main(String[] args) {
        ClienteDao dao = new ClienteDao();
        try {
            // 1. Inserción
            Cliente nuevo = new Cliente("Laura", "Gómez", "laura@correo.com",
                    "3001234567", SeguridadClave.generarHash("Clave#2026"));
            long id = dao.insertar(nuevo);
            System.out.println("1. Insertado con id = " + id);

            // 2. Consulta
            dao.consultarPorId(id)
               .ifPresent(c -> System.out.println("2. Consultado: " + c));

            // 3. Actualización
            Cliente editado = dao.consultarPorId(id).orElseThrow();
            editado.setTelefono("3109876543");
            editado.setCorreoVerificado(true);
            System.out.println("3. Actualizado: " + dao.actualizar(editado));

            // 4. Listado
            System.out.println("4. Total de clientes: " + dao.listar().size());

            // 5. Eliminación
            System.out.println("5. Eliminado: " + dao.eliminar(id));
        } catch (SQLException e) {
            System.err.println("Error de base de datos: " + e.getMessage());
        }
    }
}
