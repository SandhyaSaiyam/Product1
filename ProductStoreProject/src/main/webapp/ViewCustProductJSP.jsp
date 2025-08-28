<%@ page import="java.util.List" %>
<%@ page import="test.*" %>

<html>
<head>
    <style>
        table {
            width: 80%;
            border-collapse: collapse;
            margin: 20px auto;
            font-family: Arial, sans-serif;
        }
        th, td {
            padding: 12px;
            border: 1px solid #ccc;
            text-align: center;
        }
        th {
            background-color: #f4f4f4;
        }
        tr:hover {
            background-color: #f9f9f9;
        }
        a {
            text-decoration: none;
            color: white;
            background-color: #28a745;
            padding: 6px 12px;
            border-radius: 4px;
        }
        a:hover {
            background-color: #218838;
        }
    </style>
</head>
<body>

<%
    List<ProductBean> pb = (List<ProductBean>) request.getAttribute("view");
    if (pb != null && !pb.isEmpty()) {
%>
    <table>
        <tr>
            <th>Product Code</th>
            <th>Name</th>
            <th>Price</th>
            <th>Stock</th>
            <th>Action</th>
        </tr>
<%
        for(ProductBean p : pb) {
%>
        <tr>
            <td><%= p.getPcode() %></td>
            <td><%= p.getPname() %></td>
            <td><%= p.getPprice() %></td>
            <td><%= p.getPstock() %></td>
            <td><a href="buyservlet?pcode=<%= p.getPcode() %>">Buy</a></td>
        </tr>
<%
        }
%>
    </table>
<%
    } else {
%>
    <p style="text-align:center;">No products available.</p>
<%
    }
%>

</body>
</html>