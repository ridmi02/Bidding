package com.customer;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnect {

	private static String url = "jdbc:mysql://localhost:3306/bidding?useSSL=false"; 
	private static String userName = "root"; 
	private static String password = "Dasith89#";
	private static Connection con; 
	
	public static Connection getconnection() {
		
		try {
			Class.forName("com.mysql.jdbc.Driver");
			
			con = DriverManager.getConnection(url, userName, password);
		}
		catch(Exception e) {
			System.out.println("Database connection is not sccessfull!!");
		}
		return con;
	}

	
	
	
}
