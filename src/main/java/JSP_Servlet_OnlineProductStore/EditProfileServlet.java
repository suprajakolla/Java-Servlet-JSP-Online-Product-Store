package JSP_Servlet_OnlineProductStore;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@SuppressWarnings("serial")
@WebServlet("/editProfile")
public class EditProfileServlet extends HttpServlet {
	protected void doGet(HttpServletRequest req,HttpServletResponse res)throws ServletException,IOException{
		HttpSession hs=req.getSession(false);
		if(hs==null) {
			req.setAttribute("msg","Customer Login Expired.Please try Again<br>");
			req.getRequestDispatcher("CustMsg.jsp").forward(req, res);
		}
		else {
			CustomerBean cb=(CustomerBean)hs.getAttribute("cbean");
			req.setAttribute("cbean", cb);
			req.getRequestDispatcher("EditProfile.jsp").forward(req, res);
		}
	}

}
