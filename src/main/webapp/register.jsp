<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>Register</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>

<div class="header">
    <div><strong>Shopping App</strong></div>
    <div>
        <a href="login.jsp">Login</a>
    </div>
</div>

<div class="container">
    <h2>Register</h2>

    <form action="register" method="post">
        <input type="text" name="username" placeholder="Username" required>
        <input type="password" name="password" placeholder="Password" required>
        <button type="submit">Register</button>
    </form>

    <% if (request.getParameter("error") != null) { %>
        <p class="error">Username already exists</p>
    <% } %>
</div>

</body>
</html>