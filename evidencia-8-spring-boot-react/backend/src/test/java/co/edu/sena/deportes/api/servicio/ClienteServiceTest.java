package co.edu.sena.deportes.api.servicio;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import co.edu.sena.deportes.api.dto.RegistroClienteRequest;
import co.edu.sena.deportes.api.modelo.Cliente;
import co.edu.sena.deportes.api.repositorio.ClienteRepository;
import org.junit.jupiter.api.Test;
import org.springframework.web.server.ResponseStatusException;

/** Pruebas unitarias del servicio de clientes (JUnit 5 + Mockito). */
class ClienteServiceTest {

    private final ClienteRepository repo = mock(ClienteRepository.class);
    private final CorreoService correo = mock(CorreoService.class);
    private final ClienteService servicio = new ClienteService(repo, correo);

    private RegistroClienteRequest solicitud() {
        return new RegistroClienteRequest("Laura", "Gómez", "Laura@Correo.com",
                "Clave#2026", "tok_demo_4242");
    }

    @Test
    void registrarGuardaHashYEnviaCorreo() {
        when(repo.existsByCorreo("laura@correo.com")).thenReturn(false);
        when(repo.save(any(Cliente.class))).thenAnswer(i -> i.getArgument(0));

        Cliente guardado = servicio.registrar(solicitud());

        assertTrue(guardado.getContrasenaHash().startsWith("$2"));
        assertFalse(guardado.isCorreoVerificado());
        verify(correo).enviarVerificacion(guardado);
    }

    @Test
    void registrarRechazaCorreoDuplicado() {
        when(repo.existsByCorreo("laura@correo.com")).thenReturn(true);
        assertThrows(ResponseStatusException.class,
                () -> servicio.registrar(solicitud()));
    }
}
