
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" import="test.*"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<%
 AdminBean ab=(AdminBean)request.getAttribute("ab");
out.println("<h1> Welcome "+ab.getFullName()+" </h1>");
%>

<div style="display: flex;justify-content: space-around;">
<div style="height:35px; width:80px;background: blue; padding:5px; border-radius: 5px;">
<a href="Product.html" style="color:white;"> Add Product</a> 
</div>
<div style="height:35px; width:80px;background: blue; padding:5px; border-radius: 5px;">
<a href="ViewAllProductsServlet" style="color:white;">View All Product</a>

</div>

<div style="height:35px; width:80px;background: blue; padding:5px; border-radius: 5px;">

<a href="Logout" style="color:white;">logout</a> 
</div>

</div>

</body>
</html>