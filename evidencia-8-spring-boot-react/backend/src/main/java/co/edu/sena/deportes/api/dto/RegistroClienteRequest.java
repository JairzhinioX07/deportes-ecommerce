package co.edu.sena.deportes.api.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/** Datos que envía el frontend; se validan antes de llegar al servicio. */
public record RegistroClienteRequest(
        @NotBlank @Size(max = 80) String nombres,
        @NotBlank @Size(max = 80) String apellidos,
        @NotBlank @Email String correo,
        @NotBlank @Size(min = 8, max = 72) String contrasena,
        @NotBlank String tokenTarjeta) {
}
