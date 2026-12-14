package JSP_Servlet_OnlineProductStore;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class OrderDAO {
	public int confirmOrder(CustomerBean cb,String code,String name,Double price,Integer reqty,Double bill) {
		int k=0;
		try {
			Connection con=DBConnection.getCon();
			PreparedStatement ps=con.prepareStatement("select qty from product_60 where code=? for update");
			ps.setString(1,code);
			ResultSet rs=ps.executeQuery();
			if(rs.next()&&rs.getInt(1)>=reqty) {
				PreparedStatement ps2=con.prepareStatement("insert into orders_60(uname,pcode,pname,price,qty,bill,status)values(?,?,?,?,?,?,?)");
				ps2.setString(1,cb.getUname());
				ps2.setString(2,code);
				ps2.setString(3, name);
				ps2.setDouble(4, price);
				ps2.setInt(5,reqty);
				ps2.setDouble(6,bill );
				ps2.setString(7,"Success");
				int x=ps2.executeUpdate();
				if(x>0) {
					PreparedStatement ps3=con.prepareStatement("update product_60 set qty=qty-? where code=?");
					ps3.setInt(1, reqty);
					ps3.setString(2,code);
					k=ps3.executeUpdate();
					if(k>0) {
						con.commit();
					}
					else{
						con.rollback();
						k=0;
					}
				}
				else {
					con.rollback();
				}
				con.setAutoCommit(true);
				con.close();
				
			}
		}
		catch(Exception e) {
			e.printStackTrace();
		}
		return k;
	}
 
}
