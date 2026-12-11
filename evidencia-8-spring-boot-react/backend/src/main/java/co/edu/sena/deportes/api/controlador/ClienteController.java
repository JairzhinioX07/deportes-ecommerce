package co.edu.sena.deportes.api.controlador;

import co.edu.sena.deportes.api.dto.RegistroClienteRequest;
import co.edu.sena.deportes.api.servicio.ClienteService;
import jakarta.validation.Valid;
import java.util.Map;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/** API REST del módulo de clientes: /api/clientes */
@CrossOrigin(origins = "${app.frontend-url}")
@RestController
@RequestMapping("/api/clientes")
public class ClienteController {

    private final ClienteService servicio;

    public ClienteController(ClienteService servicio) {
        this.servicio = servicio;
    }

    /** POST /api/clientes -> 201 Created; no devuelve el hash de la clave. */
    @PostMapping
    public ResponseEntity<Map<String, Object>> registrar(
            @Valid @RequestBody RegistroClienteRequest datos) {
        var cliente = servicio.registrar(datos);
        return ResponseEntity.status(HttpStatus.CREATED).body(Map.of(
                "id", cliente.getId(),
                "correo", cliente.getCorreo(),
                "mensaje", "Revise su correo para validar el registro"));
    }

    /** GET /api/clientes/verificar?token=... -> 200 OK. */
    @GetMapping("/verificar")
    public Map<String, String> verificar(@RequestParam String token) {
        servicio.verificar(token);
        return Map.of("mensaje", "Correo verificado correctamente");
    }
}
