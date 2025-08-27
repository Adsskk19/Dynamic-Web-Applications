<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>My Jsp Page</title>
</head>
<body>
<%
	String name = (String)request.getAttribute("name");
String pass = (String)request.getAttribute("password");
%>
<h1> Hi <%=name %> you are registered successfully</h1>
<h2>Don't expose your password "<%=pass %>"</h2>

</body>
</html>