
package JSP_Servlet_OnlineProductStore;

import java.io.IOException;
import java.util.ArrayList;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@SuppressWarnings("serial")
@WebServlet("/payment")
public class PaymentServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req,
            HttpServletResponse res)
            throws ServletException, IOException {

        HttpSession hs = req.getSession(false);

        if (hs == null) {
            req.setAttribute("msg", "Session Expired");
            req.getRequestDispatcher("/CustMsg.jsp")
                    .forward(req, res);
            return;
        }

        String pcode = req.getParameter("code");
        int reqty;

        try {
            reqty = Integer.parseInt(req.getParameter("reqty"));
        } catch (NumberFormatException e) {
            req.setAttribute("msg", "Invalid Required Quantity");
            req.getRequestDispatcher("/CustMsg.jsp")
                    .forward(req, res);
            return;
        }

        if (reqty <= 0) {
            req.setAttribute("msg", "Enter a valid quantity");
            req.getRequestDispatcher("/CustMsg.jsp")
                    .forward(req, res);
            return;
        }

        ArrayList<ProductBean> al =
                (ArrayList<ProductBean>) hs.getAttribute("alist");

        if (al != null) {

            for (ProductBean pb : al) {

                if (pcode != null &&
                        pcode.trim().equals(pb.getCode())) {

                    if (reqty > pb.getQty()) {
                        req.setAttribute("msg",
                                "Required quantity is not available");

                        req.getRequestDispatcher(
                                "/quantityNotAvailable.jsp")
                                .forward(req, res);
                        return;
                    }

                    double billAmount = pb.getPrice() * reqty;

                    req.setAttribute("pbean", pb);
                    req.setAttribute("reqty", reqty);
                    req.setAttribute("billAmount", billAmount);

                    req.getRequestDispatcher("/payment.jsp")
                            .forward(req, res);
                    return;
                }
            }
        }

        req.setAttribute("msg", "Product not found");
        req.getRequestDispatcher("/CustMsg.jsp")
                .forward(req, res);
    }
}
