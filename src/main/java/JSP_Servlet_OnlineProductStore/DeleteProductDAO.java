package JSP_Servlet_OnlineProductStore;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class DeleteProductDAO {
	int k=0;
	public int deleteProduct(String pcode) {
		try {
			Connection con=DBConnection.getCon();
			PreparedStatement ps=con.prepareStatement("Delete from product_60 where code=?");
			ps.setString(1, pcode);
			k=ps.executeUpdate();			
		}
		catch(Exception e) {
			e.printStackTrace();
		}
		return k;
	}

}
