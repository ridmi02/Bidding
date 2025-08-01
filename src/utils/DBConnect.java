package utils;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnect {
    
	private static final String URL = "jdbc:mysql://localhost:3306/bidding?useSSL=false"; 

    private static final String USER = "root";
    private static final String PASSWORD = "Dasith89#";
    
    public static Connection getConnection() throws SQLException, ClassNotFoundException {
        // Load the JDBC driver (if necessary)
        Class.forName("com.mysql.jdbc.Driver");
        
        // Establish and return the connection
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}

