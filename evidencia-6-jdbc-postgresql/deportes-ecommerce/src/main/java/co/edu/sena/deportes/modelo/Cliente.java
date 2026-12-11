package co.edu.sena.deportes.modelo;
import java.time.LocalDateTime;
/** Modelo Cliente asociado a la tabla clientes. */
public class Cliente {
 private Long id;private String nombres,apellidos,correo,telefono,contrasenaHash;private boolean correoVerificado;private LocalDateTime fechaRegistro;
 public Cliente(){}
 public Cliente(String n,String a,String c,String t,String h){nombres=n;apellidos=a;correo=c;telefono=t;contrasenaHash=h;}
 public Long getId(){return id;}public void setId(Long v){id=v;}
 public String getNombres(){return nombres;}public void setNombres(String v){nombres=v;}
 public String getApellidos(){return apellidos;}public void setApellidos(String v){apellidos=v;}
 public String getCorreo(){return correo;}public void setCorreo(String v){correo=v;}
 public String getTelefono(){return telefono;}public void setTelefono(String v){telefono=v;}
 public String getContrasenaHash(){return contrasenaHash;}public void setContrasenaHash(String v){contrasenaHash=v;}
 public boolean isCorreoVerificado(){return correoVerificado;}public void setCorreoVerificado(boolean v){correoVerificado=v;}
 public LocalDateTime getFechaRegistro(){return fechaRegistro;}public void setFechaRegistro(LocalDateTime v){fechaRegistro=v;}
 @Override public String toString(){return "Cliente{id="+id+", nombres='"+nombres+" "+apellidos+"', correo='"+correo+"', verificado="+correoVerificado+"}";}
}
