
<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"
    import="JSP_Servlet_OnlineProductStore.*,java.util.*" %>

<!DOCTYPE html>
<html>

<head>

    <meta charset="ISO-8859-1">
    <title>View Products</title>

    <link rel="stylesheet" href="CSS/style.css">

    <style>
        .product-image {
            width: 100%;
            height: 200px;
            object-fit: contain;
            margin: 15px 0;
            border-radius: 8px;
        }
    </style>

</head>

<body>

    <%
        CustomerBean cb = (CustomerBean)session.getAttribute("cbean");

        ArrayList<ProductBean> al =
            (ArrayList<ProductBean>)session.getAttribute("alist");
    %>

    <div class="products-container">

        <h1>Our Products</h1>

        <p class="customer-welcome">
            Welcome, <%=cb.getFname()%>!
        </p>

        <%
            if(al == null || al.size() == 0) {
        %>

            <div class="success-container">
                <h2>Products Unavailable</h2>
                <p>Please check again later.</p>
            </div>

        <%
            }
            else {
                Iterator<ProductBean> itr = al.iterator();
        %>

            <div class="product-grid">

            <%
                while(itr.hasNext()) {

                    ProductBean pb = itr.next();
            %>

                <div class="product-card">

                    <h2><%=pb.getName()%></h2>

                    <% if(pb.getImageUrl() != null &&
                          !pb.getImageUrl().trim().isEmpty()) { %>

                        <img src="<%=pb.getImageUrl()%>"
                             alt="<%=pb.getName()%>"
                             class="product-image">

                    <% } %>

                    <p>
                        <strong>Product Code:</strong>
                        <%=pb.getCode()%>
                    </p>

                    <p>
                        <strong>Price:</strong>
                        Rs. <%=pb.getPrice()%>
                    </p>

                    <p>
                        <strong>Available Quantity:</strong>
                        <%=pb.getQty()%>
                    </p>

                    <div class="product-actions">

                        <a href="buy?code=<%=pb.getCode()%>"
                           class="dashboard-btn">
                            Buy Now
                        </a>

                    </div>

                </div>

            <%
                }
            %>

            </div>

        <%
            }
        %>

        <div class="dashboard-menu">

            <a href="custlogout" class="dashboard-btn logout-btn">
                Logout
            </a>

        </div>

    </div>

</body>
</html>
