<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>result</title>
</head>
<body>
<h1>Username : <%= application.getAttribute("user") %>   </h1>
<h1>Password : <%= session.getAttribute("pass") %> </h1>
<!-- <h1>Password : <%= request.getAttribute("pass") %>   </h1> -->

</body>
</html>