package co.edu.sena.deportes.dao;
import co.edu.sena.deportes.modelo.Cliente;
import co.edu.sena.deportes.util.ConexionBd;
import java.sql.*; import java.util.*;
/** Acceso a datos CRUD de clientes mediante JDBC parametrizado. */
public class ClienteDao {
 private static final String INSERT="INSERT INTO clientes(nombres,apellidos,correo,telefono,contrasena_hash) VALUES(?,?,?,?,?)";
 private static final String BY_ID="SELECT * FROM clientes WHERE id=?";
 private static final String ALL="SELECT * FROM clientes ORDER BY id";
 private static final String UPDATE="UPDATE clientes SET nombres=?,apellidos=?,telefono=?,correo_verificado=? WHERE id=?";
 private static final String DELETE="DELETE FROM clientes WHERE id=?";
 public long insertar(Cliente c)throws SQLException{
  try(Connection cn=ConexionBd.obtenerConexion();PreparedStatement ps=cn.prepareStatement(INSERT,Statement.RETURN_GENERATED_KEYS)){
   ps.setString(1,c.getNombres());ps.setString(2,c.getApellidos());ps.setString(3,c.getCorreo());ps.setString(4,c.getTelefono());ps.setString(5,c.getContrasenaHash());ps.executeUpdate();
   try(ResultSet rs=ps.getGeneratedKeys()){return rs.next()?rs.getLong(1):-1L;}
  }
 }
 public Optional<Cliente> consultarPorId(long id)throws SQLException{
  try(Connection cn=ConexionBd.obtenerConexion();PreparedStatement ps=cn.prepareStatement(BY_ID)){ps.setLong(1,id);try(ResultSet rs=ps.executeQuery()){return rs.next()?Optional.of(mapear(rs)):Optional.empty();}}
 }
 public List<Cliente> listar()throws SQLException{
  List<Cliente> out=new ArrayList<>();try(Connection cn=ConexionBd.obtenerConexion();PreparedStatement ps=cn.prepareStatement(ALL);ResultSet rs=ps.executeQuery()){while(rs.next())out.add(mapear(rs));}return out;
 }
 public boolean actualizar(Cliente c)throws SQLException{
  try(Connection cn=ConexionBd.obtenerConexion();PreparedStatement ps=cn.prepareStatement(UPDATE)){ps.setString(1,c.getNombres());ps.setString(2,c.getApellidos());ps.setString(3,c.getTelefono());ps.setBoolean(4,c.isCorreoVerificado());ps.setLong(5,c.getId());return ps.executeUpdate()==1;}
 }
 public boolean eliminar(long id)throws SQLException{
  try(Connection cn=ConexionBd.obtenerConexion();PreparedStatement ps=cn.prepareStatement(DELETE)){ps.setLong(1,id);return ps.executeUpdate()==1;}
 }
 private Cliente mapear(ResultSet rs)throws SQLException{
  Cliente c=new Cliente();c.setId(rs.getLong("id"));c.setNombres(rs.getString("nombres"));c.setApellidos(rs.getString("apellidos"));c.setCorreo(rs.getString("correo"));c.setTelefono(rs.getString("telefono"));c.setContrasenaHash(rs.getString("contrasena_hash"));c.setCorreoVerificado(rs.getBoolean("correo_verificado"));Timestamp t=rs.getTimestamp("fecha_registro");c.setFechaRegistro(t==null?null:t.toLocalDateTime());return c;
 }
}
