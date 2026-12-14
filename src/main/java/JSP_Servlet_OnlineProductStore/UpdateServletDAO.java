package JSP_Servlet_OnlineProductStore;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class UpdateServletDAO {
	int k=0;
	public int update(ProductBean pb) {
		try {
			Connection con=DBConnection.getCon();
			PreparedStatement ps=con.prepareStatement("Update product_60 set price=?, qty=? where code=?");
			ps.setDouble(1,pb.getPrice());
			ps.setInt(2,pb.getQty());
			ps.setString(3,pb.getCode());
			k=ps.executeUpdate();
		}
		catch(Exception e) {
			e.printStackTrace();
		}
		return k;
	}

}
