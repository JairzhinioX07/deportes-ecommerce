<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%-- Declaración: método auxiliar disponible dentro de la página --%>
<%! private String estado(boolean verificado) {
        return verificado ? "Verificado" : "Pendiente"; } %>
<html>
<head><title>Clientes registrados</title></head>
<body>
  <h1>Clientes registrados</h1>
  <%-- Scriptlet: fecha del servidor --%>
  <% java.time.LocalDate hoy = java.time.LocalDate.now(); %>
  <p>Consulta realizada el <%= hoy %></p>
  <table border="1">
    <tr><th>Id</th><th>Nombre</th><th>Correo</th><th>Estado</th></tr>
    <c:forEach var="c" items="${clientes}">
      <tr>
        <td>${c.id}</td>
        <td><c:out value="${c.nombres} ${c.apellidos}"/></td>
        <td><c:out value="${c.correo}"/></td>
        <td><%= estado(((co.edu.sena.deportes.modelo.Cliente)
                pageContext.getAttribute("c")).isCorreoVerificado()) %></td>
      </tr>
    </c:forEach>
  </table>
  <a href="registro.html">Nuevo registro</a>
</body>
</html>
