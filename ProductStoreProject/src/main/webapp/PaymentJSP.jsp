<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" import="test.*"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Payment Status</title>
<style>
    body {
        font-family: Arial, sans-serif;
        background-color: #f0f2f5;
        display: flex;
        justify-content: center;
        align-items: center;
        height: 100vh;
        margin: 0;
    }

    .container {
        background-color: white;
        padding: 30px;
        border-radius: 10px;
        box-shadow: 0 8px 20px rgba(0, 0, 0, 0.1);
        text-align: center;
        width: 400px;
    }

    .message {
        font-size: 18px;
        margin-bottom: 20px;
        color: #333;
    }

    a {
        display: inline-block;
        margin: 10px;
        padding: 10px 20px;
        background-color: #007bff;
        color: white;
        text-decoration: none;
        border-radius: 8px;
        transition: background-color 0.3s ease;
    }

    a:hover {
        background-color: #0056b3;
    }
</style>
</head>
<body>

<div class="container">
    <div class="message">
        <%
            String s = (String) request.getAttribute("pay");
            if (s != null && !s.isEmpty()) {
                out.println(s);
            } else {
                out.println("No payment status available.");
            }
        %>
    </div>

    <a href="ViewCustProducts">View All Products</a>
    
    <a href="Logout">logout</a>
