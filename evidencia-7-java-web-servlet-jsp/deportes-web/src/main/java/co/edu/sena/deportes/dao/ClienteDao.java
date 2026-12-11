package co.edu.sena.deportes.dao;

import co.edu.sena.deportes.modelo.Cliente;
import co.edu.sena.deportes.util.ConexionBd;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * Acceso a datos de clientes con JDBC: inserción, consulta,
 * actualización y eliminación.
 */
public class ClienteDao {

    private static final String SQL_INSERTAR =
            "INSERT INTO clientes (nombres, apellidos, correo, telefono, "
            + "contrasena_hash) VALUES (?, ?, ?, ?, ?)";
    private static final String SQL_CONSULTAR_ID =
            "SELECT * FROM clientes WHERE id = ?";
    private static final String SQL_LISTAR =
            "SELECT * FROM clientes ORDER BY id";
    private static final String SQL_ACTUALIZAR =
            "UPDATE clientes SET nombres = ?, apellidos = ?, telefono = ?, "
            + "correo_verificado = ? WHERE id = ?";
    private static final String SQL_ELIMINAR =
            "DELETE FROM clientes WHERE id = ?";

    /** Inserta un cliente y devuelve el identificador generado. */
    public long insertar(Cliente cliente) throws SQLException {
        try (Connection cn = ConexionBd.obtenerConexion();
             PreparedStatement ps = cn.prepareStatement(
                     SQL_INSERTAR, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, cliente.getNombres());
            ps.setString(2, cliente.getApellidos());
            ps.setString(3, cliente.getCorreo());
            ps.setString(4, cliente.getTelefono());
            ps.setString(5, cliente.getContrasenaHash());
            ps.executeUpdate();
            try (ResultSet claves = ps.getGeneratedKeys()) {
                return claves.next() ? claves.getLong(1) : -1L;
            }
        }
    }

    /** Consulta un cliente por su identificador. */
    public Optional<Cliente> consultarPorId(long id) throws SQLException {
        try (Connection cn = ConexionBd.obtenerConexion();
             PreparedStatement ps = cn.prepareStatement(SQL_CONSULTAR_ID)) {
            ps.setLong(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? Optional.of(mapear(rs)) : Optional.empty();
            }
        }
    }

    /** Lista todos los clientes registrados. */
    public List<Cliente> listar() throws SQLException {
        List<Cliente> resultado = new ArrayList<>();
        try (Connection cn = ConexionBd.obtenerConexion();
             PreparedStatement ps = cn.prepareStatement(SQL_LISTAR);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                resultado.add(mapear(rs));
            }
        }
        return resultado;
    }

    /** Actualiza los datos editables; devuelve true si se modificó una fila. */
    public boolean actualizar(Cliente cliente) throws SQLException {
        try (Connection cn = ConexionBd.obtenerConexion();
             PreparedStatement ps = cn.prepareStatement(SQL_ACTUALIZAR)) {
            ps.setString(1, cliente.getNombres());
            ps.setString(2, cliente.getApellidos());
            ps.setString(3, cliente.getTelefono());
            ps.setBoolean(4, cliente.isCorreoVerificado());
            ps.setLong(5, cliente.getId());
            return ps.executeUpdate() == 1;
        }
    }

    /** Elimina un cliente; devuelve true si la fila existía. */
    public boolean eliminar(long id) throws SQLException {
        try (Connection cn = ConexionBd.obtenerConexion();
             PreparedStatement ps = cn.prepareStatement(SQL_ELIMINAR)) {
            ps.setLong(1, id);
            return ps.executeUpdate() == 1;
        }
    }

    /** Convierte la fila actual del ResultSet en un objeto Cliente. */
    private Cliente mapear(ResultSet rs) throws SQLException {
        Cliente c = new Cliente();
        c.setId(rs.getLong("id"));
        c.setNombres(rs.getString("nombres"));
        c.setApellidos(rs.getString("apellidos"));
        c.setCorreo(rs.getString("correo"));
        c.setTelefono(rs.getString("telefono"));
        c.setContrasenaHash(rs.getString("contrasena_hash"));
        c.setCorreoVerificado(rs.getBoolean("correo_verificado"));
        Timestamp t = rs.getTimestamp("fecha_registro");
        c.setFechaRegistro(t == null ? null : t.toLocalDateTime());
        return c;
    }
}
