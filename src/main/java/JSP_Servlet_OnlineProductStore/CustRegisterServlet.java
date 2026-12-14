package JSP_Servlet_OnlineProductStore;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@SuppressWarnings("serial")
@WebServlet("/register")
public class CustRegisterServlet extends HttpServlet {
	protected void doPost(HttpServletRequest req,HttpServletResponse res)throws ServletException,IOException{
		CustomerBean cb=new CustomerBean();
		cb.setUname(req.getParameter("uname"));
		cb.setPword(req.getParameter("pword"));
		cb.setFname(req.getParameter("fname"));
		cb.setLname(req.getParameter("lname"));
		cb.setAddr(req.getParameter("addr"));
		cb.setMid(req.getParameter("mid"));
		cb.setPhnno(Long.parseLong(req.getParameter("phno")));
		int k=new CustRegisterDAO().insert(cb);
		if(k>0) {
			req.setAttribute("msg","Registration Successful<br>");
			req.getRequestDispatcher("register.jsp").forward(req, res);	
		}
		else {
			req.setAttribute("msg", "Invalid UserName or Password");
			req.getRequestDispatcher("CustMsg.jsp").forward(req, res);
		}
	}

}
