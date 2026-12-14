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
@WebServlet("/buyProducts")
public class BuyProductsServlet extends HttpServlet {
	@Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {
        doPost(req, res);
    }

	protected void doPost(HttpServletRequest req,HttpServletResponse res)throws ServletException,IOException{
		HttpSession hs=req.getSession(false);
		if(hs==null) {
			req.setAttribute("msg","Session Expired<br>");
			req.getRequestDispatcher("CustMsg.jsp").forward(req, res);
		}
		else {
			 String pcode = req.getParameter("code");
			 Integer reqty=Integer.parseInt(req.getParameter("reqty"));
		        ArrayList<ProductBean> al =
		                (ArrayList<ProductBean>) hs.getAttribute("alist");
		        Iterator<ProductBean> itr = al.iterator();

		        while (itr.hasNext()) {

		            ProductBean pb = itr.next();
		            if (pcode != null && pcode.trim().equals(pb.getCode())) {
		                req.setAttribute("pbean", pb);
		                req.setAttribute("reqty",reqty);
		                req.getRequestDispatcher("/buyProducts.jsp").forward(req, res);
		                return;
		            }
		        }    }
		}
	}

