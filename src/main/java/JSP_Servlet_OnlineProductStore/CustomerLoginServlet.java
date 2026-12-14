package JSP_Servlet_OnlineProductStore;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@SuppressWarnings("serial")
@WebServlet("/custlogin")
public class CustomerLoginServlet extends HttpServlet {
	protected void doPost(HttpServletRequest req, HttpServletResponse res)throws ServletException,IOException{
		String uName=req.getParameter("uname");
		String pWord=req.getParameter("pword");
		CustomerBean cb=new CustomerLoginDAO().customerLogin(uName, pWord);
		if(cb==null) {
			req.setAttribute("msg", "Invalid UserName or Password<br>");
			req.getRequestDispatcher("CustMsg.jsp").forward(req, res);
		}
		else {
			HttpSession hs=req.getSession();
			hs.setAttribute("cbean",cb);
			req.getRequestDispatcher("CustLogin.jsp").forward(req, res);
		}
		
	}

}
