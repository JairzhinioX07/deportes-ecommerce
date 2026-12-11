<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html><html lang="es"><head><meta charset="UTF-8"><title>Registro exitoso</title></head><body>
<h1>¡Registro exitoso!</h1><p>Gracias, <c:out value="${cliente.nombres}"/>. Su registro con el correo <strong><c:out value="${cliente.correo}"/></strong> fue recibido.</p><a href="clientes">Ver listado</a></body></html>
