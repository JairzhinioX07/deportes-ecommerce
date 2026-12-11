package co.edu.sena.deportes.dao;
import co.edu.sena.deportes.modelo.Cliente;import co.edu.sena.deportes.util.ConexionBd;import java.sql.*;import java.util.*;
/** Operaciones CRUD de clientes con PreparedStatement. */
public class ClienteDao {
 private static final String INS="INSERT INTO clientes(nombres,apellidos,correo,telefono,contrasena_hash) VALUES(?,?,?,?,?)";
 private static final String BYID="SELECT * FROM clientes WHERE id=?";private static final String ALL="SELECT * FROM clientes ORDER BY id";
 private static final String UPD="UPDATE clientes SET nombres=?,apellidos=?,telefono=?,correo_verificado=? WHERE id=?";private static final String DEL="DELETE FROM clientes WHERE id=?";
 public long insertar(Cliente c)throws SQLException{try(Connection cn=ConexionBd.obtenerConexion();PreparedStatement ps=cn.prepareStatement(INS,Statement.RETURN_GENERATED_KEYS)){ps.setString(1,c.getNombres());ps.setString(2,c.getApellidos());ps.setString(3,c.getCorreo());ps.setString(4,c.getTelefono());ps.setString(5,c.getContrasenaHash());ps.executeUpdate();try(ResultSet r=ps.getGeneratedKeys()){return r.next()?r.getLong(1):-1;}}}
 public Optional<Cliente> consultarPorId(long id)throws SQLException{try(Connection cn=ConexionBd.obtenerConexion();PreparedStatement ps=cn.prepareStatement(BYID)){ps.setLong(1,id);try(ResultSet r=ps.executeQuery()){return r.next()?Optional.of(mapear(r)):Optional.empty();}}}
 public List<Cliente> listar()throws SQLException{List<Cliente> l=new ArrayList<>();try(Connection cn=ConexionBd.obtenerConexion();PreparedStatement ps=cn.prepareStatement(ALL);ResultSet r=ps.executeQuery()){while(r.next())l.add(mapear(r));}return l;}
 public boolean actualizar(Cliente c)throws SQLException{try(Connection cn=ConexionBd.obtenerConexion();PreparedStatement ps=cn.prepareStatement(UPD)){ps.setString(1,c.getNombres());ps.setString(2,c.getApellidos());ps.setString(3,c.getTelefono());ps.setBoolean(4,c.isCorreoVerificado());ps.setLong(5,c.getId());return ps.executeUpdate()==1;}}
 public boolean eliminar(long id)throws SQLException{try(Connection cn=ConexionBd.obtenerConexion();PreparedStatement ps=cn.prepareStatement(DEL)){ps.setLong(1,id);return ps.executeUpdate()==1;}}
 private Cliente mapear(ResultSet r)throws SQLException{Cliente c=new Cliente();c.setId(r.getLong("id"));c.setNombres(r.getString("nombres"));c.setApellidos(r.getString("apellidos"));c.setCorreo(r.getString("correo"));c.setTelefono(r.getString("telefono"));c.setContrasenaHash(r.getString("contrasena_hash"));c.setCorreoVerificado(r.getBoolean("correo_verificado"));Timestamp t=r.getTimestamp("fecha_registro");c.setFechaRegistro(t==null?null:t.toLocalDateTime());return c;}
}
