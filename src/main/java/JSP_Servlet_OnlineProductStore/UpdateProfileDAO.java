package JSP_Servlet_OnlineProductStore;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class UpdateProfileDAO  {
	int k=0;
	public int updateProfile(CustomerBean cb) {
		try{
			Connection con=DBConnection.getCon();
			PreparedStatement ps=con.prepareStatement("update customer60 set addr=?,mid=?,phno=? where username=? and password=?");
			ps.setString(1,cb.getAddr());
			ps.setString(2, cb.getMid());
			ps.setLong(3,cb.getPhnno());
			ps.setString(4,cb.getUname());
			ps.setString(5, cb.getPword());
			k=ps.executeUpdate();
		}
		catch(Exception e) {
			e.printStackTrace();
		}
		return k;
	}
}
