
<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"
    import="JSP_Servlet_OnlineProductStore.*" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="ISO-8859-1">
    <title>View Profile</title>

    <link rel="stylesheet" href="CSS/style.css">
</head>
<body>

    <%
        CustomerBean cb=(CustomerBean)session.getAttribute("cbean");
    %>

    <div class="profile-container">

        <h1>My Profile</h1>

        <p class="customer-welcome">
            Welcome, <%=cb.getFname()%>!
        </p>

        <div class="profile-details">

            <p>
                <strong>First Name:</strong>
                <%=cb.getFname()%>
            </p>

            <p>
                <strong>Last Name:</strong>
                <%=cb.getLname()%>
            </p>

            <p>
                <strong>Address:</strong>
                <%=cb.getAddr()%>
            </p>

            <p>
                <strong>Mail ID:</strong>
                <%=cb.getMid()%>
            </p>

            <p>
                <strong>Phone Number:</strong>
                <%=cb.getPhnno()%>
            </p>

        </div>

        <div class="dashboard-menu">

            <a href="editProfile" class="dashboard-btn">
                Edit Profile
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
