<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" import="java.util.*" import="test.*"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Product List</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            background-color: #f0f2f5;
            padding: 40px;
        }

        h2 {
            text-align: center;
            color: #333;
        }

        table {
            width: 80%;
            margin: 0 auto;
            border-collapse: collapse;
            background-color: #ffffff;
            box-shadow: 0 2px 8px rgba(0, 0, 0, 0.1);
        }

        th, td {
            padding: 12px 16px;
            border: 1px solid #ddd;
            text-align: center;
        }

        th {
            background-color: #007bff;
            color: white;
        }

        tr:hover {
            background-color: #f1f1f1;
        }

        .btn {
            padding: 6px 12px;
            border: none;
            border-radius: 4px;
            text-decoration: none;
            font-size: 14px;
            cursor: pointer;
        }

        .btn-edit {
            background-color: #28a745;
            color: white;
        }

        .btn-delete {
            background-color: #dc3545;
            color: white;
        }
    </style>
</head>
<body>

<h2>Product List</h2>

<%
    List<ProductBean> productList = (List<ProductBean>) request.getAttribute("view");
    if (productList != null && !productList.isEmpty()) {
%>
    <table>
        <thead>
            <tr>
                <th>Product Code</th>
                <th>Product Name</th>
                <th>Price</th>
                <th>Stock</th>
                <th>Actions</th>
            </tr>
        </thead>
        <tbody>
        <%
            for (ProductBean pb : productList) {
        %>
            <tr>
                <td><%= pb.getPcode() %></td>
                <td><%= pb.getPname() %></td>
                <td><%= pb.getPprice() %></td>
                <td><%= pb.getPstock() %></td>
                <td>
                    <a class="btn btn-edit" href="EditServlet?pcode=<%= pb.getPcode() %>">Edit</a>
                    <a class="btn btn-delete" href="DeleteServlet?pcode=<%= pb.getPcode() %>">Delete</a>
                </td>
            </tr>
        <%
            }
        %>
        </tbody>
    </table>
<%
    } else {
%>
    <p style="text-align:center; color: #555;">No products available.</p>
<%
    }
%>

</body>
</html>