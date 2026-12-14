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
@WebServlet("/edit")
public class EditServlet extends HttpServlet {
	protected void doGet(HttpServletRequest req, HttpServletResponse res)throws ServletException,IOException{
		HttpSession hs=req.getSession(false);
		if(hs==null) {
			req.setAttribute("msg","Session Expired<br>");
			req.getRequestDispatcher("Msg.jsp").forward(req, res);
		}
		else {
			String pcode=req.getParameter("code");
			ArrayList<ProductBean>al=(ArrayList<ProductBean>)hs.getAttribute("alist");
			Iterator<ProductBean> itr=al.iterator();
			while(itr.hasNext()) {
				ProductBean pb=(ProductBean)itr.next();
				if(pcode.equals(pb.getCode())) {
					req.setAttribute("pbean", pb);
					req.getRequestDispatcher("Edit.jsp").forward(req, res);
					break;
				}
			}
			
		}
	}

}
