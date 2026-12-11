package co.edu.sena.deportes.api.modelo;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.Instant;

/** Entidad JPA que representa a un cliente de la tienda deportiva. */
@Entity
@Table(name = "clientes")
public class Cliente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 80)
    private String nombres;

    @Column(nullable = false, length = 80)
    private String apellidos;

    @Column(nullable = false, unique = true, length = 120)
    private String correo;

    @Column(name = "contrasena_hash", nullable = false)
    private String contrasenaHash;

    /** Token entregado por la pasarela; nunca se guarda el número de tarjeta. */
    @Column(name = "token_tarjeta")
    private String tokenTarjeta;

    @Column(name = "token_verificacion", length = 64)
    private String tokenVerificacion;

    @Column(name = "correo_verificado", nullable = false)
    private boolean correoVerificado;

    @Column(name = "fecha_registro", nullable = false)
    private Instant fechaRegistro = Instant.now();

    // --- getters y setters (resumidos) ---
    public Long getId() { return id; }
    public String getNombres() { return nombres; }
    public void setNombres(String nombres) { this.nombres = nombres; }
    public String getApellidos() { return apellidos; }
    public void setApellidos(String apellidos) { this.apellidos = apellidos; }
    public String getCorreo() { return correo; }
    public void setCorreo(String correo) { this.correo = correo; }
    public String getContrasenaHash() { return contrasenaHash; }
    public void setContrasenaHash(String hash) { this.contrasenaHash = hash; }
    public String getTokenTarjeta() { return tokenTarjeta; }
    public void setTokenTarjeta(String token) { this.tokenTarjeta = token; }
    public String getTokenVerificacion() { return tokenVerificacion; }
    public void setTokenVerificacion(String token) { this.tokenVerificacion = token; }
    public boolean isCorreoVerificado() { return correoVerificado; }
    public void setCorreoVerificado(boolean verificado) {
        this.correoVerificado = verificado;
    }
    public Instant getFechaRegistro() { return fechaRegistro; }
}
