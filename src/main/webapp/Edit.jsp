
<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"
    import="JSP_Servlet_OnlineProductStore.*" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="ISO-8859-1">
    <title>Edit Product</title>

    <link rel="stylesheet" href="CSS/style.css">
</head>
<body>

    <%
        AdminBean ab=(AdminBean)session.getAttribute("abean");
        ProductBean pb=(ProductBean)request.getAttribute("pbean");
    %>

    <div class="form-container">

        <h1>Edit Product</h1>

        <p class="customer-welcome">
            Admin: <%=ab.getFname()%>
        </p>

        <form action="update" method="post">

            <input type="hidden" name="pcode"
                value="<%=pb.getCode()%>">

            <label>Product Price:</label>
            <input type="number" name="price"
                value="<%=pb.getPrice()%>" min="0" step="any" required>

            <label>Product Quantity:</label>
            <input type="number" name="qty"
                value="<%=pb.getQty()%>" min="0" required>

            <input type="submit" value="Update Product">

        </form>

    </div>

</body>
</html>
