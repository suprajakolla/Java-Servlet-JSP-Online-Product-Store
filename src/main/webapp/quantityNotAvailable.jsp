
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Quantity Not Available</title>
<link rel="stylesheet" href="CSS/style.css">
</head>
<body>

<div class="success-container">

    <h1 style="color: #dc2626;">Sorry!</h1>

    <p class="success-message">
        <%= request.getAttribute("msg") %>
    </p>

    <a href="viewProduct" class="dashboard-btn">
        Back to Products
    </a>

</div>

</body>
</html>
