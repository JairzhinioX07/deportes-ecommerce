package co.edu.sena.deportes.api.modelo;
import jakarta.persistence.*;import java.time.Instant;
/** Entidad JPA de clientes. */
@Entity @Table(name="clientes")
public class Cliente {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @Column(nullable=false,length=80) private String nombres;
 @Column(nullable=false,length=80) private String apellidos;
 @Column(nullable=false,unique=true,length=120) private String correo;
 @Column(name="contrasena_hash",nullable=false,length=200) private String contrasenaHash;
 @Column(name="token_tarjeta",length=200) private String tokenTarjeta;
 @Column(name="token_verificacion",length=64) private String tokenVerificacion;
 @Column(name="correo_verificado",nullable=false) private boolean correoVerificado=false;
 @Column(name="fecha_registro",nullable=false) private Instant fechaRegistro=Instant.now();
 public Long getId(){return id;}public String getNombres(){return nombres;}public void setNombres(String v){nombres=v;}
 public String getApellidos(){return apellidos;}public void setApellidos(String v){apellidos=v;}
 public String getCorreo(){return correo;}public void setCorreo(String v){correo=v;}
 public String getContrasenaHash(){return contrasenaHash;}public void setContrasenaHash(String v){contrasenaHash=v;}
 public String getTokenTarjeta(){return tokenTarjeta;}public void setTokenTarjeta(String v){tokenTarjeta=v;}
 public String getTokenVerificacion(){return tokenVerificacion;}public void setTokenVerificacion(String v){tokenVerificacion=v;}
 public boolean isCorreoVerificado(){return correoVerificado;}public void setCorreoVerificado(boolean v){correoVerificado=v;}
 public Instant getFechaRegistro(){return fechaRegistro;}
}
