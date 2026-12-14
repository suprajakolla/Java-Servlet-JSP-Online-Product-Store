
<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"
    import="JSP_Servlet_OnlineProductStore.*" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="ISO-8859-1">
    <title>Edit Profile</title>

    <link rel="stylesheet" href="CSS/style.css">
</head>
<body>

    <%
        CustomerBean cb=(CustomerBean)session.getAttribute("cbean");
    %>

    <div class="form-container">

        <h1>Edit Profile</h1>

        <p class="customer-welcome">
            Customer: <%=cb.getFname()%>
        </p>

        <form action="updateProfile" method="post">

            <label>Address:</label>
            <input type="text" name="addr"
                value="<%=cb.getAddr()%>" required>

            <label>Mail ID:</label>
            <input type="email" name="mid"
                value="<%=cb.getMid()%>" required>

            <label>Phone Number:</label>
            <input type="text" name="phnno"
                value="<%=cb.getPhnno()%>" required>

            <input type="submit" value="Update Profile">

        </form>

    </div>

</body>
</html>
