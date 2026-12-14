
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"
    import="JSP_Servlet_OnlineProductStore.*,java.util.*" %>

<!DOCTYPE html>
<html>

<head>
    <meta charset="UTF-8">
    <title>View All Products</title>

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
        AdminBean ab = (AdminBean)session.getAttribute("abean");

        ArrayList<ProductBean> al =
            (ArrayList<ProductBean>)session.getAttribute("alist");
    %>

    <div class="products-container">

        <h1>Product Management</h1>

        <%
            if(ab == null) {
        %>

            <div class="success-container">
                <h2>Session Expired</h2>
                <p>Please login again.</p>
                <a href="home.html" class="login-btn">Login</a>
            </div>

        <%
            }
            else {
        %>

            <p class="customer-welcome">
                Welcome, Admin <%=ab.getFname()%>
            </p>

            <%
                if(al == null || al.size() == 0) {
            %>

                <div class="success-container">
                    <h2>Products Unavailable</h2>
                    <p>No products are currently available.</p>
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
                            ₹<%=pb.getPrice()%>
                        </p>

                        <p>
                            <strong>Available Quantity:</strong>
                            <%=pb.getQty()%>
                        </p>

                        <div class="product-actions">

                            <a href="edit?code=<%=pb.getCode()%>"
                               class="dashboard-btn">
                                Edit
                            </a>

                            <a href="delete?code=<%=pb.getCode()%>"
                               class="dashboard-btn logout-btn">
                                Delete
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

                <a href="product.html" class="dashboard-btn">
                    Add Product
                </a>

                <a href="logout" class="dashboard-btn logout-btn">
                    Logout
                </a>

            </div>

        <%
            }
        %>

    </div>

</body>
</html>
