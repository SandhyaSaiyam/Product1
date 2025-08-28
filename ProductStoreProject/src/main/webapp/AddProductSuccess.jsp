<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>

<%
  String s=(String)request.getAttribute("msg");
out.println(s);
%>
<a href="ViewAllProductsServlet"/>View All Products</a>
<a href="">Logout</a>
</body>
</html>