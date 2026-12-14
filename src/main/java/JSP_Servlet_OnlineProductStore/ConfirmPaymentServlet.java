package JSP_Servlet_OnlineProductStore;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
@SuppressWarnings("serial")
@WebServlet("/confirmPayment")
public class ConfirmPaymentServlet extends HttpServlet {
	protected void doPost(HttpServletRequest req,HttpServletResponse res)throws ServletException,IOException{
		HttpSession hs=req.getSession(false);
		if(hs==null) {
			req.setAttribute("msg","Customer Session Expired.Please Try again<br>");
			req.getRequestDispatcher("CustMsg.jsp").forward(req, res);
			return;
		}
		else {
			CustomerBean cb=(CustomerBean)hs.getAttribute("cbean");
			String code=req.getParameter("code");
			String name=req.getParameter("name");
			Double price=Double.parseDouble(req.getParameter("price"));
			Integer qty=Integer.parseInt(req.getParameter("qty"));
			Integer reqty=Integer.parseInt(req.getParameter("reqty"));
			Double billAmt=Double.parseDouble(req.getParameter("bill"));
			int k=new OrderDAO().confirmOrder(cb, code, name, price, reqty, billAmt);
			if(k>0) {
				req.setAttribute("bill", billAmt);
				req.setAttribute("reqty",reqty);
				req.setAttribute("name",name);
				req.getRequestDispatcher("PaymentSuccess.jsp").forward(req, res);
			}
			else
			{
			    ProductBean pb = new ProductBean();

			    pb.setCode(code);
			    pb.setName(name);
			    pb.setPrice(price);
			    pb.setQty(qty);

			    req.setAttribute("pbean", pb);
			    req.setAttribute("reqty", reqty);
			    req.setAttribute("billAmount", billAmt);

			    req.setAttribute("msg",
			        "Order Failed. Please Check product availability.<br>");

			    req.getRequestDispatcher("payment.jsp").forward(req, res);
			}
		}
	}
	

}
