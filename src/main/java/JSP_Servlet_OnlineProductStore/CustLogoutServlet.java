package JSP_Servlet_OnlineProductStore;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@SuppressWarnings("serial")
@WebServlet("/custlogout")
public class CustLogoutServlet extends HttpServlet {
	protected void doGet(HttpServletRequest req, HttpServletResponse res)throws ServletException,IOException{
		HttpSession hs=req.getSession(false);
		if(hs==null) {
		req.setAttribute("msg","Session Expired<br>");
		req.getRequestDispatcher("CustMsg.jsp").forward(req, res);
		}
		else {
			hs.removeAttribute("cbean");
			hs.invalidate();
			req.setAttribute("msg","Customer Logout Successfully<br>");
			req.getRequestDispatcher("CustLogout.jsp").forward(req, res);		}
	}

}
