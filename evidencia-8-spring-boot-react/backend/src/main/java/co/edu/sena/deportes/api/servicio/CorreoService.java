package co.edu.sena.deportes.api.servicio;
import co.edu.sena.deportes.api.modelo.Cliente;import org.springframework.beans.factory.annotation.Value;import org.springframework.mail.SimpleMailMessage;import org.springframework.mail.javamail.JavaMailSender;import org.springframework.stereotype.Service;
/** Envía correo de verificación; requiere SMTP real configurado. */
@Service public class CorreoService {
 private final JavaMailSender enviador;private final String urlApi;
 public CorreoService(JavaMailSender enviador,@Value("${app.backend-url}") String urlApi){this.enviador=enviador;this.urlApi=urlApi;}
 public void enviarVerificacion(Cliente cliente){
  SimpleMailMessage m=new SimpleMailMessage();m.setTo(cliente.getCorreo());m.setSubject("Confirma tu registro");
  m.setText("Hola "+cliente.getNombres()+",\n\nValida tu registro en:\n"+urlApi+"/api/clientes/verificar?token="+cliente.getTokenVerificacion());enviador.send(m);
 }
}
