
<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"
    import="JSP_Servlet_OnlineProductStore.*,java.util.*" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="ISO-8859-1">
    <title>Buy Product</title>

    <link rel="stylesheet" href="CSS/style.css">
</head>
<body>

    <%
        CustomerBean cb=(CustomerBean)session.getAttribute("cbean");
        ProductBean pb=(ProductBean)request.getAttribute("pbean");
    %>

    <div class="form-container buy-container">

        <h1>Buy Product</h1>

        <p class="customer-welcome">
            Welcome Customer <%=cb.getFname()%>
        </p>

        <form action="buyProducts" method="post">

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
                placeholder="Enter required quantity"
                min="1" required>

            <input type="submit" value="Buy Product">

        </form>

    </div>

</body>
</html>
