
<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="ISO-8859-1">
    <title>Update Profile</title>

    <link rel="stylesheet" href="CSS/style.css">
</head>
<body>

    <%
        String msg=(String)request.getAttribute("msg");
    %>

    <div class="success-container">

        <h1>Profile Update</h1>

        <p class="success-message">
            <%=msg%>
        </p>

        <div class="dashboard-menu">

            <a href="viewProfile" class="dashboard-btn">
                View Profile
            </a>

            <a href="viewProduct" class="dashboard-btn">
                View Products
            </a>

            <a href="custLogout" class="dashboard-btn logout-btn">
                Logout
            </a>

        </div>

    </div>

</body>
</html>
