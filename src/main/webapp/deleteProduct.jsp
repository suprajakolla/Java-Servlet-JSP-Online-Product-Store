
<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"
    import="JSP_Servlet_OnlineProductStore.*" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="ISO-8859-1">
    <title>Product Deleted</title>

    <link rel="stylesheet" href="CSS/style.css">
</head>
<body>

    <%
        AdminBean ab=(AdminBean)session.getAttribute("abean");
        String msg=(String)request.getAttribute("msg");
    %>

    <div class="dashboard-container">

        <h1>Product Deletion Status</h1>

        <p class="customer-welcome">
            Admin: <%=ab.getFname()%>
        </p>

        <p class="success-message">
            <%=msg%>
        </p>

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
