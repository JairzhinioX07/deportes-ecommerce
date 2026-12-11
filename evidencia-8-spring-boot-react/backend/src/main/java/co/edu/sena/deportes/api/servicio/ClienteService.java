package co.edu.sena.deportes.api.servicio;

import co.edu.sena.deportes.api.dto.RegistroClienteRequest;
import co.edu.sena.deportes.api.modelo.Cliente;
import co.edu.sena.deportes.api.repositorio.ClienteRepository;
import java.util.UUID;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

/** Lógica de negocio del registro y la verificación de clientes. */
@Service
public class ClienteService {

    private final ClienteRepository repositorio;
    private final CorreoService correoService;
    private final BCryptPasswordEncoder codificador = new BCryptPasswordEncoder();

    public ClienteService(ClienteRepository repositorio, CorreoService correoService) {
        this.repositorio = repositorio;
        this.correoService = correoService;
    }

    /** Registra al cliente y envía el correo de confirmación y validación. */
    @Transactional
    public Cliente registrar(RegistroClienteRequest datos) {
        String correo = datos.correo().trim().toLowerCase();
        if (repositorio.existsByCorreo(correo)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                    "El correo ya está registrado");
        }
        Cliente cliente = new Cliente();
        cliente.setNombres(datos.nombres().trim());
        cliente.setApellidos(datos.apellidos().trim());
        cliente.setCorreo(correo);
        cliente.setContrasenaHash(codificador.encode(datos.contrasena()));
        cliente.setTokenTarjeta(datos.tokenTarjeta());
        cliente.setTokenVerificacion(UUID.randomUUID().toString().replace("-", ""));
        Cliente guardado = repositorio.save(cliente);
        correoService.enviarVerificacion(guardado);
        return guardado;
    }

    /** Marca el correo como verificado usando el token recibido por email. */
    @Transactional
    public void verificar(String token) {
        Cliente cliente = repositorio.findByTokenVerificacion(token)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Token de verificación inválido"));
        cliente.setCorreoVerificado(true);
        cliente.setTokenVerificacion(null);
    }
}
