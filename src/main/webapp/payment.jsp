
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"
    import="JSP_Servlet_OnlineProductStore.*"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Confirm Payment</title>

<link rel="stylesheet" href="CSS/style.css">

</head>
<body>

<div class="payment-container">

    <h1>Confirm Payment</h1>

    <%
        ProductBean pb = (ProductBean) request.getAttribute("pbean");

        int reqty = (Integer) request.getAttribute("reqty");

        double billAmount =
                (Double) request.getAttribute("billAmount");
    %>

    <form action="confirmPayment" method="post">

        <div class="payment-row">
            <label>Product Code:</label>
            <input type="text" name="code"
                value="<%=pb.getCode()%>" readonly>
        </div>

        <div class="payment-row">
            <label>Product Name:</label>
            <input type="text" name="name"
                value="<%=pb.getName()%>" readonly>
        </div>

        <div class="payment-row">
            <label>Product Price:</label>
            <input type="text" name="price"
                value="<%=pb.getPrice()%>" readonly>
        </div>

        <div class="payment-row">
            <label>Available Quantity:</label>
            <input type="text" name="qty"
                value="<%=pb.getQty()%>" readonly>
        </div>

        <div class="payment-row">
            <label>Required Quantity:</label>
            <input type="text" name="reqty"
                value="<%=reqty%>" readonly>
        </div>

        <div class="payment-row">
            <label>Total Bill:</label>
            <input type="text" name="bill"
                value="<%=billAmount%>" readonly>
        </div>

        <input type="submit" value="Confirm Payment">

    </form>

</div>

</body>
</html>
