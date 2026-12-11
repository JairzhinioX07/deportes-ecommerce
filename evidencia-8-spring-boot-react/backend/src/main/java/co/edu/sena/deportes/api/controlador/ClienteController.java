package co.edu.sena.deportes.api.controlador;
import co.edu.sena.deportes.api.dto.RegistroClienteRequest;import co.edu.sena.deportes.api.servicio.ClienteService;import jakarta.validation.Valid;import java.util.Map;
import org.springframework.http.*;import org.springframework.web.bind.annotation.*;
/** API REST de registro y verificación de clientes. */
@CrossOrigin(origins="${app.frontend-url}") @RestController @RequestMapping("/api/clientes")
public class ClienteController {
 private final ClienteService servicio;public ClienteController(ClienteService s){servicio=s;}
 @PostMapping public ResponseEntity<Map<String,Object>> registrar(@Valid @RequestBody RegistroClienteRequest d){
  var c=servicio.registrar(d);return ResponseEntity.status(HttpStatus.CREATED).body(Map.of("id",c.getId(),"correo",c.getCorreo(),"mensaje","Revise su correo para validar el registro"));
 }
 @GetMapping("/verificar") public Map<String,String> verificar(@RequestParam String token){servicio.verificar(token);return Map.of("mensaje","Correo verificado correctamente");}
}
