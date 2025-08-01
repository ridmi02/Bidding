package onlineBiddingSystem;


import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class PrageethEShoppingController {

    // Insert Data Function
    public static boolean insertData(String name,String email, String telephone,String contact_Reason) {
        boolean isSuccess = false;
        String sql = "INSERT INTO contactus (name,email, telephone, contact_Reason) VALUES (?, ?, ?, ?)";

        try (Connection con = PrageethDbConnection.getConnection();
             PreparedStatement pstmt = con.prepareStatement(sql)) {

            pstmt.setString(1, name);
            pstmt.setString(2, email);
            pstmt.setString(3, telephone);
            pstmt.setString(4, contact_Reason);
          

            isSuccess = pstmt.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return isSuccess;
    }

    // Get data by ID
    public static List<PrageethEShoppingModel> getById(String id) {
        List<PrageethEShoppingModel> products = new ArrayList<>();
        String sql = "SELECT * FROM contactus WHERE id = ?";

        try (Connection con = PrageethDbConnection.getConnection();
             PreparedStatement pstmt = con.prepareStatement(sql)) {

            pstmt.setInt(1, Integer.parseInt(id));
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    PrageethEShoppingModel product = new PrageethEShoppingModel(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("email"),
                        rs.getString("telephone"),
                        rs.getString("contact_Reason")
                    );
                    products.add(product);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return products;
    }

    // Get all data
    public static List<PrageethEShoppingModel> getAllEShopping() {
        List<PrageethEShoppingModel> products = new ArrayList<>();
        String sql = "SELECT * FROM contactus";

        try (Connection con = PrageethDbConnection.getConnection();
             PreparedStatement pstmt = con.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {

            while (rs.next()) {
                PrageethEShoppingModel product = new PrageethEShoppingModel(
                    rs.getInt("id"),
                    rs.getString("name"),
                    rs.getString("email"),
                    rs.getString("telephone"),
                    rs.getString("contact_Reason")                
                    );
                products.add(product);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return products;
    }

    // Update Data
    public static boolean updateData(String id, String name,String email, String telephone,String contact_Reason) {
        boolean isSuccess = false;
        String sql = "UPDATE contactus SET name = ?, email = ?, telephone = ?, contact_Reason = ?  WHERE id = ?";

        try (Connection con = PrageethDbConnection.getConnection();
             PreparedStatement pstmt = con.prepareStatement(sql)) {

            pstmt.setString(1, name);
            pstmt.setString(2, email);
            pstmt.setString(3, telephone);
            pstmt.setString(4, contact_Reason);
            pstmt.setInt(5, Integer.parseInt(id));

            isSuccess = pstmt.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return isSuccess;
    }

    // Delete Data
    public static boolean deleteData(String id) {
        boolean isSuccess = false;
        String sql = "DELETE FROM contactus WHERE id = ?";

        try (Connection con = PrageethDbConnection.getConnection();
             PreparedStatement pstmt = con.prepareStatement(sql)) {

            pstmt.setInt(1, Integer.parseInt(id));
            isSuccess = pstmt.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return isSuccess;
    }
}
