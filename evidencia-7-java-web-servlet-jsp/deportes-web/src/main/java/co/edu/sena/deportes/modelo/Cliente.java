package co.edu.sena.deportes.modelo;
import java.time.LocalDateTime;
/** Entidad Cliente del módulo web. */
public class Cliente {
 private Long id; private String nombres,apellidos,correo,telefono,contrasenaHash;
 private boolean correoVerificado; private LocalDateTime fechaRegistro;
 public Cliente() {}
 public Cliente(String nombres,String apellidos,String correo,String telefono,String hash) {
  this.nombres=nombres;this.apellidos=apellidos;this.correo=correo;this.telefono=telefono;this.contrasenaHash=hash;
 }
 public Long getId(){return id;} public void setId(Long v){id=v;}
 public String getNombres(){return nombres;} public void setNombres(String v){nombres=v;}
 public String getApellidos(){return apellidos;} public void setApellidos(String v){apellidos=v;}
 public String getCorreo(){return correo;} public void setCorreo(String v){correo=v;}
 public String getTelefono(){return telefono;} public void setTelefono(String v){telefono=v;}
 public String getContrasenaHash(){return contrasenaHash;} public void setContrasenaHash(String v){contrasenaHash=v;}
 public boolean isCorreoVerificado(){return correoVerificado;} public void setCorreoVerificado(boolean v){correoVerificado=v;}
 public LocalDateTime getFechaRegistro(){return fechaRegistro;} public void setFechaRegistro(LocalDateTime v){fechaRegistro=v;}
}
