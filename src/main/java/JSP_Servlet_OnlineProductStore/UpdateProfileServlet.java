package JSP_Servlet_OnlineProductStore;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@SuppressWarnings("serial")
@WebServlet("/updateProfile")
public class UpdateProfileServlet extends HttpServlet {
	protected void doPost(HttpServletRequest req,HttpServletResponse res)throws ServletException,IOException{
		HttpSession hs=req.getSession(false);
		if(hs==null) {
			req.setAttribute("msg","Customer Session Expired.Please Try Again<br>");
			req.getRequestDispatcher("CustMsg.jsp").forward(req, res);
		}
		else {
			String addr=req.getParameter("addr");
			String mid=req.getParameter("mid");
			Long phno=Long.parseLong(req.getParameter("phnno"));
			CustomerBean cb=(CustomerBean)hs.getAttribute("cbean");
			cb.setAddr(addr);
			cb.setMid(mid);
			cb.setPhnno(phno);
			int k=new UpdateProfileDAO().updateProfile(cb);
			if(k>0) {
				req.setAttribute("msg","Profile Updated Successfully<br>");
				req.getRequestDispatcher("UpdateProfile.jsp").forward(req, res);
			}
			else {
				req.setAttribute("msg","Profile Updation Failed<br>");
				req.getRequestDispatcher("CustMsg.jsp").forward(req, res);
			}
		}
	}

}
