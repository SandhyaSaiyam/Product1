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
   ProductBean pb=(ProductBean)request.getAttribute("pb") ;


 
%>
<form action="edit" method="post">
  <input type="hidden" name="code" value=<%=pb.getPcode() %>>
  Product Price:
<input type="number" name="pp" value=<%=pb.getPprice() %>>

Product Stock/Quantity
<input type="number" name="pq" value=<%=pb.getPstock() %>>


<input type="submit" value="Update"/>
</form>


</body>
</html>