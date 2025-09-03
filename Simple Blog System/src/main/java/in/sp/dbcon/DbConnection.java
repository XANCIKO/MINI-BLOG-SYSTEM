package in.sp.dbcon;

import java.sql.Connection;
import java.sql.DriverManager;

public class DbConnection {
	private static final String server = "jdbc:mysql://localhost:3306/mini_blog";
	private static final String username = "root";
	private static final String password = "ABINASH@2020";
	
	public static Connection getConnection() {
		Connection con = null;
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			con = DriverManager.getConnection(server,username,password);
		}
		catch(Exception e) {
			e.printStackTrace();
		}
		
		return con;
	}
}
