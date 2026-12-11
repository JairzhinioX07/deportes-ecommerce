package co.edu.sena.deportes.api.dto;
import jakarta.validation.constraints.*;
/** Datos validados que recibe el endpoint de registro. */
public record RegistroClienteRequest(@NotBlank @Size(max=80) String nombres,
 @NotBlank @Size(max=80) String apellidos,@NotBlank @Email String correo,
 @NotBlank @Size(min=8,max=72) String contrasena,@NotBlank String tokenTarjeta){}
