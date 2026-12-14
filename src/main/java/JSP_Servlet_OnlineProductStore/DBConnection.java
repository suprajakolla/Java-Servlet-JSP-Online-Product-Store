package JSP_Servlet_OnlineProductStore;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {
	public static Connection con=null;
	static {
	try {
		Class.forName("oracle.jdbc.OracleDriver");
		con=DriverManager.getConnection(DBInfo.dburl,DBInfo.uname,DBInfo.pword);
		
	}
	catch(Exception e) {
		e.printStackTrace();
	}
	}
	public static Connection getCon() {
		return con;
	}

}
