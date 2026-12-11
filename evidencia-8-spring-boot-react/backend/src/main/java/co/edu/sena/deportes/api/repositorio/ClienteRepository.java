package co.edu.sena.deportes.api.repositorio;
import co.edu.sena.deportes.api.modelo.Cliente;import java.util.Optional;import org.springframework.data.jpa.repository.JpaRepository;
/** Repositorio JPA de clientes. */
public interface ClienteRepository extends JpaRepository<Cliente,Long>{
 boolean existsByCorreo(String correo);Optional<Cliente> findByTokenVerificacion(String tokenVerificacion);
}
