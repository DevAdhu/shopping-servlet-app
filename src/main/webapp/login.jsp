<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page language="java" contentType="text/html; charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <title>Login</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>

<div class="header">
    <div><strong>Shopping App</strong></div>
    <div>
        <a href="register.jsp">Register</a>
    </div>
</div>

<div class="container">
    <h2>Login</h2>

    <form action="login" method="post">
        <input type="text" name="username" placeholder="Username" required>
        <input type="password" name="password" placeholder="Password" required>
        <button type="submit">Login</button>
    </form>

    <% if (request.getParameter("error") != null) { %>
        <p class="error">Invalid username or password</p>
    <% } %>

    <% if ("1".equals(request.getParameter("registered"))) { %>
        <p class="success">Registration successful. Please login.</p>
    <% } %>
</div>

</body>
</html>