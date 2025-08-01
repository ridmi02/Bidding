package Controller;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBconnect {

    public Connection getConnection() throws ClassNotFoundException, SQLException {
        String url = "jdbc:mysql://localhost:3306/bidding?useSSL=false"; 
        String user = "root";
        String pass = "Dasith89#";

        // Load the MySQL JDBC driver
        Class.forName("com.mysql.jdbc.Driver");
        
        // Establish a connection to the database
        Connection conn = DriverManager.getConnection(url, user, pass);
        
      
        return conn;  
    }
}
