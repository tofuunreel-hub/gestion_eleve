<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Confirmation ajout Eleve</title>
</head>
<body>

<%
String result = (String)request.getAttribute("txtconfirmationadd");
out.println(result);
%>

</body>
</html>