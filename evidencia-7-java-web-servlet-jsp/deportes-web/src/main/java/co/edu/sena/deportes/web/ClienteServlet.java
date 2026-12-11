package co.edu.sena.deportes.web;
import co.edu.sena.deportes.dao.ClienteDao; import co.edu.sena.deportes.modelo.Cliente; import co.edu.sena.deportes.util.SeguridadClave;
import jakarta.servlet.*; import jakarta.servlet.annotation.WebServlet; import jakarta.servlet.http.*;
import java.io.IOException; import java.sql.SQLException;
/** Controlador web de clientes para Jakarta Servlet 6 / Tomcat 10.1. */
@WebServlet(name="ClienteServlet",urlPatterns="/clientes")
public class ClienteServlet extends HttpServlet {
 private final ClienteDao dao=new ClienteDao();
 @Override protected void doGet(HttpServletRequest req,HttpServletResponse resp)throws ServletException,IOException{
  try{req.setAttribute("clientes",dao.listar());req.getRequestDispatcher("/lista.jsp").forward(req,resp);}
  catch(SQLException e){throw new ServletException("No se pudo consultar los clientes",e);}
 }
 @Override protected void doPost(HttpServletRequest req,HttpServletResponse resp)throws ServletException,IOException{
  req.setCharacterEncoding("UTF-8");String n=req.getParameter("nombres"),a=req.getParameter("apellidos"),mail=req.getParameter("correo"),pw=req.getParameter("contrasena");
  if(n==null||n.isBlank()||a==null||a.isBlank()||mail==null||!mail.contains("@")||pw==null||pw.length()<8){resp.sendError(400,"Datos de registro incompletos o inválidos");return;}
  try{Cliente c=new Cliente(n.trim(),a.trim(),mail.trim().toLowerCase(),req.getParameter("telefono"),SeguridadClave.generarHash(pw));long id=dao.insertar(c);if(id<0)throw new SQLException("No se obtuvo el identificador generado");c.setId(id);req.setAttribute("cliente",c);req.getRequestDispatcher("/confirmacion.jsp").forward(req,resp);}
  catch(SQLException e){if("23505".equals(e.getSQLState())){resp.sendError(409,"El correo ya está registrado");return;}throw new ServletException("No se pudo registrar al cliente",e);}
 }
}
