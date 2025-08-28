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
    
ProductBean pb=(ProductBean)request.getAttribute("pbuy");

   
%>

<%
 out.println("code:"+pb.getPcode()+"<br>");
out.println("Name:"+pb.getPname()+"<br>");
out.println("Price:"+pb.getPprice()+"<br>");
out.println("Stock:"+pb.getPstock()+"<br>");
%>
<form action="productbill" method="post">
   
   <input type="hidden" name="pcode" value="<%=pb.getPcode() %>">
   Reqired Qty: <input type="number"  name="qty">
   
   <input type="submit" value="Buy Product">
   
   
</form>
</body>
</html>