package co.edu.sena.deportes.api.servicio;

import co.edu.sena.deportes.api.modelo.Cliente;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

/** Envío de correos transaccionales (registro y, más adelante, compras). */
@Service
public class CorreoService {

    private final JavaMailSender enviador;
    private final String urlApi;

    public CorreoService(JavaMailSender enviador,
                         @Value("${app.backend-url}") String urlApi) {
        this.enviador = enviador;
        this.urlApi = urlApi;
    }

    /** Correo con el enlace que valida el registro del cliente. */
    public void enviarVerificacion(Cliente cliente) {
        SimpleMailMessage mensaje = new SimpleMailMessage();
        mensaje.setTo(cliente.getCorreo());
        mensaje.setSubject("Confirma tu registro");
        mensaje.setText("Hola " + cliente.getNombres() + ",\n\n"
                + "Para validar tu registro ingresa a:\n"
                + urlApi + "/api/clientes/verificar?token=" + cliente.getTokenVerificacion());
        enviador.send(mensaje);
    }
}
