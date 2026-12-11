package co.edu.sena.deportes.modelo;

import java.time.LocalDateTime;

/** Entidad Cliente del diagrama de clases (tabla clientes). */
public class Cliente {

    private Long id;
    private String nombres;
    private String apellidos;
    private String correo;
    private String telefono;
    private String contrasenaHash;
    private boolean correoVerificado;
    private LocalDateTime fechaRegistro;

    public Cliente() {
    }

    public Cliente(String nombres, String apellidos, String correo,
                   String telefono, String contrasenaHash) {
        this.nombres = nombres;
        this.apellidos = apellidos;
        this.correo = correo;
        this.telefono = telefono;
        this.contrasenaHash = contrasenaHash;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getNombres() { return nombres; }
    public void setNombres(String nombres) { this.nombres = nombres; }
    public String getApellidos() { return apellidos; }
    public void setApellidos(String apellidos) { this.apellidos = apellidos; }
    public String getCorreo() { return correo; }
    public void setCorreo(String correo) { this.correo = correo; }
    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }
    public String getContrasenaHash() { return contrasenaHash; }
    public void setContrasenaHash(String hash) { this.contrasenaHash = hash; }
    public boolean isCorreoVerificado() { return correoVerificado; }
    public void setCorreoVerificado(boolean verificado) {
        this.correoVerificado = verificado;
    }
    public LocalDateTime getFechaRegistro() { return fechaRegistro; }
    public void setFechaRegistro(LocalDateTime fecha) { this.fechaRegistro = fecha; }

    @Override
    public String toString() {
        return "Cliente{id=" + id + ", nombres='" + nombres + " " + apellidos
                + "', correo='" + correo + "', verificado=" + correoVerificado + "}";
    }
}
