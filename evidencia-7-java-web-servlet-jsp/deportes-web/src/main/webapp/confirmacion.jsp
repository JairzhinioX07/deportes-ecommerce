<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<html>
<head><title>Registro exitoso</title></head>
<body>
  <h1>¡Registro exitoso!</h1>
  <p>Gracias, <c:out value="${cliente.nombres}"/>. Su registro con el correo
     <strong><c:out value="${cliente.correo}"/></strong> fue recibido.
     La validación por correo la gestiona el módulo de notificaciones.</p>
  <a href="clientes">Ver listado</a>
</body>
</html>
