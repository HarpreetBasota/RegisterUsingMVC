<%@ page language="java" contentType="text/html; charset=UTF-8"
         pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>User Registration</title>
</head>
<body>
    <h2>Register</h2>

    <%
        String errorMessage = (String) request.getAttribute("errorMessage");
        if (errorMessage != null) {
    %>
        <p style="color:red;"><%= errorMessage %></p>
    <%
        }
    %>

    <form action="register" method="post">
        First Name: <input type="text" name="firstName" required><br><br>
        Last Name:  <input type="text" name="lastName" required><br><br>
        Username:   <input type="text" name="username" required><br><br>
        Password:   <input type="password" name="password" required><br><br>
        <input type="submit" value="Register">
    </form>
</body>
</html>
