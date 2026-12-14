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
@WebServlet("/update")
public class UpdateProductServlet extends HttpServlet {
	public void doPost(HttpServletRequest req, HttpServletResponse res)throws ServletException,IOException{
		HttpSession hs=req.getSession(false);
		if(hs==null) {
			req.setAttribute("msg", "Session Expired<br>");
			req.getRequestDispatcher("Msg.jsp").forward(req, res);
		}
		else {
			ArrayList<ProductBean> al=(ArrayList<ProductBean>)hs.getAttribute("alist");
			String pCode=req.getParameter("pcode");
			Double pPrice=Double.parseDouble(req.getParameter("price"));
			Integer pQty=Integer.parseInt(req.getParameter("qty"));
			Iterator itr=al.iterator();
			while(itr.hasNext()) {
				ProductBean pb=(ProductBean)itr.next();
				if(pCode.equals(pb.getCode())) {
					pb.setPrice(pPrice);
					pb.setQty(pQty);
					int k=new UpdateServletDAO().update(pb);
					if(k>0) {
						req.setAttribute("msg","Product Updated Successfully<br>");
						req.getRequestDispatcher("updateProduct.jsp").forward(req, res);
					}
					else
					{
						req.setAttribute("msg","Product updation failed<br>");
						req.getRequestDispatcher("Msg.jsp").forward(req, res);
					}
				}
			}
		}
	}

}
