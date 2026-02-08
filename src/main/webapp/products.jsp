<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ page import="java.util.List" %>
<%@ page import="com.shop.model.Product" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Products</title>
<link rel="stylesheet" href="css/style.css">
</head>
<body>

<h2>Products</h2>

<div class="product-grid">

<%
    List<Product> products = (List<Product>) request.getAttribute("products");
    for (Product p : products) {
%>

    <div class="product-card">
    <img
        class="product-img"
        src="<%= request.getContextPath() %>/images/<%= p.getImage() %>"
        alt="<%= p.getName() %>"
    />      
    <div class="product-name"><%= p.getName() %></div>
    <div class="product-price">₹ <%= p.getPrice() %></div>
    <div class="product-stock">Stock: <%= p.getStock() %></div>

    <button class="btn-cart">Add to Cart</button>
    </div>

<%
    }
%>

</div>

</body>
</html>