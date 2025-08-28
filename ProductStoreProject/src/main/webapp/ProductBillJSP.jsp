<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" import="test.*"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Billing Summary</title>
<style>
    body {
        font-family: 'Segoe UI', Tahoma, sans-serif;
        background: linear-gradient(135deg, #e3efff, #ffffff);
        display: flex;
        justify-content: center;
        align-items: center;
        min-height: 100vh;
        margin: 0;
    }

    .card {
        background: white;
        padding: 40px 30px;
        border-radius: 16px;
        box-shadow: 0 12px 25px rgba(0, 0, 0, 0.1);
        max-width: 500px;
        width: 90%;
    }

    h2 {
        text-align: center;
        margin-bottom: 25px;
        color: #333;
    }

    .info {
        font-size: 16px;
        color: #444;
        margin-bottom: 20px;
        line-height: 1.6;
    }

    .btn-group {
        display: flex;
        gap: 15px;
        justify-content: center;
        margin-top: 20px;
    }

    .btn {
        background-color: #007bff;
        color: white;
        text-decoration: none;
        padding: 12px 24px;
        border: none;
        border-radius: 8px;
        font-size: 16px;
        transition: background-color 0.3s ease;
        cursor: pointer;
    }

    .btn:hover {
        background-color: #0056b3;
    }

    .btn-back {
        background-color: #6c757d;
    }

    .btn-back:hover {
        background-color: #495057;
    }

    .highlight {
        font-weight: bold;
        color: #222;
    }
</style>
</head>
<body>

<div class="card">
    <h2>Billing Summary</h2>
    <div class="info">
        <%
            ProductBean pb = (ProductBean) request.getAttribute("bill");
            int qty = (int) request.getAttribute("qty");
            int pprice = (int) request.getAttribute("pprice");
            int total = (int) request.getAttribute("total");
        %>
        Product Code: <%= pb.getPcode() %><br>
        Product Name: <%= pb.getPname() %><br>
        Price per Unit: ₹<%= pprice %><br>
        Quantity Requested: <%= qty %><br>
        <span class="highlight">Total Amount: ₹<%= total %></span>
    </div>

    <form action="payment" method="post" class="btn-group">
        <input type="hidden" name="pcode" value="<%= pb.getPcode() %>">
        <input type="hidden" name="ubuy" value="<%= qty %>">
        
        <input type="submit" value="Proceed to Payment" class="btn">
        
        <a href="ViewCustProducts" class="btn btn-back">Back</a>
    </form>
</div>

</body>
</html>
