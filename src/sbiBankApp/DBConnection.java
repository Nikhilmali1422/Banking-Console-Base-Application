package sbiBankApp;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {
	private static Connection cn;
	
	public static Connection getConnection() {
		
		try {
			if(cn == null) {
				Class.forName("com.mysql.cj.jdbc.Driver");
				String username = "root";
				String password = "";
				String url = "jdbc:mysql://localhost:3306/banksystem";
				cn = DriverManager.getConnection(url, username, password);
			}
		}
		
		catch(Exception e) {
			System.out.println(e);
		}
		
		return cn;
		
	}

}
