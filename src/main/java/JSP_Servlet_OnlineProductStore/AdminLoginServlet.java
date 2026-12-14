package JSP_Servlet_OnlineProductStore;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@SuppressWarnings("serial")
@WebServlet("/adminlogin")
public class AdminLoginServlet extends HttpServlet{
	protected void doPost(HttpServletRequest req,HttpServletResponse res) throws ServletException,IOException{
		String uname=req.getParameter("uname");
		String pword=req.getParameter("pword");
		AdminBean ab=new AdminLoginDAO().login(uname, pword);
		if(ab==null) {
			req.setAttribute("msg","Invalid Username or Password....<br>");
			req.getRequestDispatcher("Msg.jsp").forward(req, res);
		}
		else {
			HttpSession hs=req.getSession();
			hs.setAttribute("abean",ab);
			req.getRequestDispatcher("AdminLogin.jsp").forward(req, res);
			
		}
		
	}

}
