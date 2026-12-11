<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html><html lang="es"><head><meta charset="UTF-8"><title>Clientes registrados</title></head><body>
<h1>Clientes registrados</h1><p>Consulta realizada el <%= java.time.LocalDate.now() %></p>
<table border="1"><thead><tr><th>Id</th><th>Nombre</th><th>Correo</th><th>Estado</th></tr></thead><tbody>
<c:forEach var="cliente" items="${clientes}"><tr><td><c:out value="${cliente.id}"/></td><td><c:out value="${cliente.nombres} ${cliente.apellidos}"/></td><td><c:out value="${cliente.correo}"/></td><td><c:choose><c:when test="${cliente.correoVerificado}">Verificado</c:when><c:otherwise>Pendiente</c:otherwise></c:choose></td></tr></c:forEach>
</tbody></table><a href="registro.html">Nuevo registro</a></body></html>
