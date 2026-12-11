package co.edu.sena.deportes.web;

import co.edu.sena.deportes.dao.ClienteDao;
import co.edu.sena.deportes.modelo.Cliente;
import co.edu.sena.deportes.util.SeguridadClave;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.SQLException;

/** Controlador web del módulo de clientes (Jakarta Servlet 6 / Tomcat 10.1). */
@WebServlet(name = "ClienteServlet", urlPatterns = "/clientes")
public class ClienteServlet extends HttpServlet {

    private final ClienteDao clienteDao = new ClienteDao();

    /** GET: consulta. Reenvía a lista.jsp con los clientes como atributo. */
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        try {
            req.setAttribute("clientes", clienteDao.listar());
            req.getRequestDispatcher("/lista.jsp").forward(req, resp);
        } catch (SQLException e) {
            throw new ServletException("No se pudo consultar los clientes", e);
        }
    }

    /** POST: registra al cliente y muestra la página de confirmación. */
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        String nombres = req.getParameter("nombres");
        String apellidos = req.getParameter("apellidos");
        String correo = req.getParameter("correo");
        String contrasena = req.getParameter("contrasena");

        // Validación en el servidor (la del navegador no es suficiente)
        if (nombres == null || nombres.isBlank() || apellidos == null
                || apellidos.isBlank() || correo == null
                || !correo.contains("@") || contrasena == null
                || contrasena.length() < 8) {
            resp.sendError(HttpServletResponse.SC_BAD_REQUEST,
                    "Datos de registro incompletos o inválidos");
            return;
        }
        try {
            Cliente cliente = new Cliente(nombres.trim(),
                    apellidos.trim(), correo.trim().toLowerCase(),
                    req.getParameter("telefono"),
                    SeguridadClave.generarHash(contrasena));
            long id = clienteDao.insertar(cliente);
            cliente.setId(id);
            req.setAttribute("cliente", cliente);
            req.getRequestDispatcher("/confirmacion.jsp").forward(req, resp);
        } catch (SQLException e) {
            // 23505 = violación de la restricción UNIQUE (correo repetido)
            if ("23505".equals(e.getSQLState())) {
                resp.sendError(HttpServletResponse.SC_CONFLICT,
                        "El correo ya está registrado");
                return;
            }
            throw new ServletException("No se pudo registrar al cliente", e);
        }
    }
}
