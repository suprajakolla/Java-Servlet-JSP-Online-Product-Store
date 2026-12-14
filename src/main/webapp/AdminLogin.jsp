
<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"
    import="JSP_Servlet_OnlineProductStore.*" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="ISO-8859-1">
    <title>Admin Dashboard</title>

    <link rel="stylesheet" href="CSS/style.css">
</head>
<body>

    <div class="dashboard-container">

        <h1>Online Product Store</h1>

        <h2>
            Welcome Admin
            <%= ((AdminBean)session.getAttribute("abean")).getFname() %>!
        </h2>

        <div class="dashboard-menu">

            <a href="product.html" class="dashboard-btn">
                Add Product
            </a>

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
