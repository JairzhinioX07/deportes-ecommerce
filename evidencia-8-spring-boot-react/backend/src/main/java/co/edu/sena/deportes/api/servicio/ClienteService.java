package co.edu.sena.deportes.api.servicio;
import co.edu.sena.deportes.api.dto.RegistroClienteRequest;import co.edu.sena.deportes.api.modelo.Cliente;import co.edu.sena.deportes.api.repositorio.ClienteRepository;
import java.util.UUID;import org.springframework.http.HttpStatus;import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;import org.springframework.stereotype.Service;import org.springframework.transaction.annotation.Transactional;import org.springframework.web.server.ResponseStatusException;
/** Lógica de negocio del registro y verificación. */
@Service public class ClienteService {
 private final ClienteRepository repositorio;private final CorreoService correoService;private final BCryptPasswordEncoder codificador=new BCryptPasswordEncoder();
 public ClienteService(ClienteRepository r,CorreoService c){repositorio=r;correoService=c;}
 @Transactional public Cliente registrar(RegistroClienteRequest d){
  String correo=d.correo().trim().toLowerCase();if(repositorio.existsByCorreo(correo))throw new ResponseStatusException(HttpStatus.CONFLICT,"El correo ya está registrado");
  Cliente c=new Cliente();c.setNombres(d.nombres().trim());c.setApellidos(d.apellidos().trim());c.setCorreo(correo);c.setContrasenaHash(codificador.encode(d.contrasena()));c.setTokenTarjeta(d.tokenTarjeta());c.setTokenVerificacion(UUID.randomUUID().toString().replace("-",""));
  Cliente guardado=repositorio.save(c);correoService.enviarVerificacion(guardado);return guardado;
 }
 @Transactional public void verificar(String token){
  Cliente c=repositorio.findByTokenVerificacion(token).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"Token de verificación inválido"));
  c.setCorreoVerificado(true);c.setTokenVerificacion(null);
 }
}
