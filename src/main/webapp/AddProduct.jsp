
<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="ISO-8859-1">
    <title>Admin Dashboard</title>

    <link rel="stylesheet" href="CSS/style.css">
</head>
<body>

    <div class="dashboard-container">

        <h1>Admin Dashboard</h1>

        <p class="success-message">
            <%
                String msg = (String)request.getAttribute("msg");
                out.println(msg);
            %>
        </p>

        <div class="dashboard-menu">

            <a href="viewAllProduct" class="dashboard-btn">
                View All Products
            </a>

            <a href="logout" class="dashboard-btn logout-btn">
                Logout
            </a>

        </div>

    </div>

</body>
</html>
