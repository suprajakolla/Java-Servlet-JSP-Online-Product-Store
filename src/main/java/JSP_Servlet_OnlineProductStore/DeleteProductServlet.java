package JSP_Servlet_OnlineProductStore;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@SuppressWarnings("serial")
@WebServlet("/delete")
public class DeleteProductServlet extends HttpServlet {
	protected void doGet(HttpServletRequest req,HttpServletResponse res)throws ServletException, IOException {
		HttpSession hs=req.getSession(false);
		if(hs==null) {
			req.setAttribute("msg","Session Expired<br>");
			req.getRequestDispatcher("Msg.jsp").forward(req, res);
		}
		else {
			String pCode=req.getParameter("code");
			int k=new DeleteProductDAO().deleteProduct(pCode);
			if(k>0) {
				req.setAttribute("msg","Product Deleted Successfully<br>");
				req.getRequestDispatcher("deleteProduct.jsp").forward(req, res);
			}
			else {
				req.setAttribute("msg","Product Deletion Failed<br>");
				req.getRequestDispatcher("Msg.jsp").forward(req, res);
			}
		}
		
	}

}
