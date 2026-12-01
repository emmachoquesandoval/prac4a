<%--
  Created by IntelliJ IDEA.
  User: daw2a
  Date: 1/12/26
  Time: 16:53
  To change this template use File | Settings | File Templates.
--%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<html>
<head>
<title>Sin mensajes</title>
<meta charset="UTF-8">
<link href="estilos.css" rel="stylesheet" type="text/css" />
</head>
<body>
  <div class="content">
    <h2>
     Lo siento <%=request.getParameter("nombre")%>, no tiene mensajes
    </h2>
    <br/><br/><br/><br/>
    <a href="index.html">Inicio</a>
  </div>
</body>
</html>
