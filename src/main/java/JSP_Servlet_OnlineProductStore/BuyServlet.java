
package JSP_Servlet_OnlineProductStore;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@SuppressWarnings("serial")
@WebServlet("/buy")
public class BuyServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {
        doPost(req, res);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {
        HttpSession hs = req.getSession(false);

        if (hs == null) {
            System.out.println("Session is null");
            req.setAttribute("msg", "Session Expired");
            req.getRequestDispatcher("/CustMsg.jsp").forward(req, res);
            return;
        }

        String pcode = req.getParameter("code");
        ArrayList<ProductBean> al =
                (ArrayList<ProductBean>) hs.getAttribute("alist");
        Iterator<ProductBean> itr = al.iterator();

        while (itr.hasNext()) {

            ProductBean pb = itr.next();
            if (pcode != null && pcode.trim().equals(pb.getCode())) {
                req.setAttribute("pbean", pb);
                req.getRequestDispatcher("/buy.jsp").forward(req, res);
                return;
            }
        }    }
}
