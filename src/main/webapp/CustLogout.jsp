
<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="ISO-8859-1">
    <title>Customer Logout</title>

    <link rel="stylesheet" href="CSS/style.css">
</head>
<body>

    <div class="success-container">

        <h1>Logged Out Successfully!</h1>

        <p class="success-message">
            <%
                String msg=(String)request.getAttribute("msg");
                out.println(msg);
            %>
        </p>

        <a href="home.html" class="login-btn">Login Again</a>

    </div>

</body>
</html>
