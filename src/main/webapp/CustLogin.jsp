
<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"
    import="JSP_Servlet_OnlineProductStore.*" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="ISO-8859-1">
    <title>Customer Dashboard</title>

    <link rel="stylesheet" href="CSS/style.css">
</head>
<body>

    <div class="dashboard-container">

        <h1>Online Product Store</h1>

        <h2>
            Welcome Customer
            <%= ((CustomerBean)session.getAttribute("cbean")).getFname() %>
        </h2>

        <div class="dashboard-menu">

            <a href="viewProfile" class="dashboard-btn">
                View Profile
            </a>

            <a href="viewProduct" class="dashboard-btn">
                View Products
            </a>

            <a href="custlogout" class="dashboard-btn logout-btn">
                Logout
            </a>

        </div>

    </div>

</body>
</html>
