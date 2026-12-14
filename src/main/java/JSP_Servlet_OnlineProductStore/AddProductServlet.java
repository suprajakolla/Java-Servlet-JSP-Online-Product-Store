
package JSP_Servlet_OnlineProductStore;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@SuppressWarnings("serial")
@WebServlet("/addProduct")
public class AddProductServlet extends HttpServlet {

    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        HttpSession hs = req.getSession(false);

        if (hs == null) {
            req.setAttribute("msg", "Session expired..<br>");
            req.getRequestDispatcher("Msg.jsp").forward(req, res);
        }
        else {
            ProductBean pb = new ProductBean();

            pb.setCode(req.getParameter("code"));
            pb.setName(req.getParameter("name"));
            pb.setPrice(Double.parseDouble(req.getParameter("price")));
            pb.setQty(Integer.parseInt(req.getParameter("qty")));
            pb.setImageUrl(req.getParameter("imageUrl"));

            int k = new AddProductDAO().insert(pb);

            if (k > 0) {
                req.setAttribute("msg", "Product Added Successfully..<br>");
                req.getRequestDispatcher("AddProduct.jsp").forward(req, res);
            }
            else {
                req.setAttribute("msg", "Product failed to add");
                req.getRequestDispatcher("Msg.jsp").forward(req, res);
            }
        }
    }
}
