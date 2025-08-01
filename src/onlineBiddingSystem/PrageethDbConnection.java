package onlineBiddingSystem;

import java.sql.Connection;
import java.sql.DriverManager;

public class PrageethDbConnection {

	private static String url = "jdbc:mysql://localhost:3306/bidding";
    private static String user = "root";
    private static String pass = "Dasith89#";
    private static Connection con;

    public static Connection getConnection() {
        try {
            Class.forName("com.mysql.jdbc.Driver");
            con = DriverManager.getConnection(url, user, pass);
        } catch (Exception e) {
            System.out.println("Database Not Connect !");
        }
        return con;
    }
}
