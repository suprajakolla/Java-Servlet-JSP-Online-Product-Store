package JSP_Servlet_OnlineProductStore;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class AdminLoginDAO {
	public AdminBean ab=null;
	public AdminBean login(String uname,String pword) {
	try {
		Connection con=DBConnection.getCon();
		PreparedStatement ps=con.prepareStatement("select * from admin60 where username=? and password=?");
		ps.setString(1,uname);
		ps.setString(2, pword);
		ResultSet rs=ps.executeQuery();
		
		if(rs.next()) {
			ab=new AdminBean();
			ab.setUname(rs.getString(1));
			ab.setPword(rs.getString(2));
			ab.setFname(rs.getString(3));
			ab.setLname(rs.getString(4));
			ab.setAddr(rs.getString(5));
			ab.setMid(rs.getString(6));
			ab.setPhnno(rs.getLong(7));
		}
	}
	catch(Exception e) {
		e.printStackTrace();
	}
	return ab;
}

}
