
<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"
    import="JSP_Servlet_OnlineProductStore.*,java.util.*" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="ISO-8859-1">
    <title>Payment Details</title>

    <link rel="stylesheet" href="CSS/style.css">
</head>
<body>

    <%
        CustomerBean cb=(CustomerBean)session.getAttribute("cbean");

        ProductBean pb=(ProductBean)request.getAttribute("pbean");

        Integer reqty=(Integer)request.getAttribute("reqty");
    %>

    <div class="form-container payment-container">

        <h1>Payment Details</h1>

        <p class="customer-welcome">
            Customer: <%=cb.getFname()%>
        </p>

        <form action="payment" method="post">

            <label>Product Code:</label>
            <input type="text" name="code"
                value="<%=pb.getCode()%>" readonly>

            <label>Product Name:</label>
            <input type="text" name="name"
                value="<%=pb.getName()%>" readonly>

            <label>Product Price:</label>
            <input type="text" name="price"
                value="<%=pb.getPrice()%>" readonly>

            <label>Product Quantity:</label>
            <input type="text" name="qty"
                value="<%=pb.getQty()%>" readonly>

            <label>Required Quantity:</label>
            <input type="number" name="reqty"
                value="<%=reqty%>" readonly>

            <label>Bill Amount:</label>
            <input type="number" name="bill"
                value="<%=reqty*pb.getPrice()%>" readonly>

            <input type="submit" value="Proceed to Payment">

        </form>

    </div>

</body>
</html>
