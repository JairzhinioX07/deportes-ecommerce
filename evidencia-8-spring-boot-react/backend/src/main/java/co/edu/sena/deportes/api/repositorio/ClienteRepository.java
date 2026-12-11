package co.edu.sena.deportes.api.repositorio;

import co.edu.sena.deportes.api.modelo.Cliente;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

/** Spring Data genera la implementación en tiempo de ejecución. */
public interface ClienteRepository extends JpaRepository<Cliente, Long> {

    boolean existsByCorreo(String correo);

    Optional<Cliente> findByTokenVerificacion(String tokenVerificacion);
}
