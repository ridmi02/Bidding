package Services;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

import Model.products;
import utils.DBConnect;

public class BidServices {

    public void regBid(products pro) {
        String query = "INSERT INTO mybids (product_ID, Bidding_Amount, phone_num) VALUES (?, ?, ?)";
        try (Connection conn = DBConnect.getConnection();
             PreparedStatement preparedStatement = conn.prepareStatement(query)) {
            preparedStatement.setString(1, pro.getProductid());
            preparedStatement.setDouble(2, pro.getBiddingAmount());
            preparedStatement.setString(3, pro.getPhone());
            preparedStatement.executeUpdate();
        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace(); // Consider logging instead of printing
        }
    }

    public boolean validate(products pro) {
        String query = "SELECT * FROM mybids WHERE product_ID = ? AND phone_num = ?";
        try (Connection conn = DBConnect.getConnection();
             PreparedStatement preparedStatement = conn.prepareStatement(query)) {
            preparedStatement.setString(1, pro.getProductid());
            preparedStatement.setString(2, pro.getPhone());
            try (ResultSet rs = preparedStatement.executeQuery()) {
                return rs.next();
            }
        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
        }
        return false;
    }

    public products getOne(products pro) {
        String query = "SELECT * FROM mybids WHERE product_ID = ? AND phone_num = ?";
        try (Connection conn = DBConnect.getConnection();
             PreparedStatement preparedStatement = conn.prepareStatement(query)) {
            preparedStatement.setString(1, pro.getProductid());
            preparedStatement.setString(2, pro.getPhone());
            try (ResultSet rs = preparedStatement.executeQuery()) {
                if (rs.next()) {
                    pro.setProductid(rs.getString("product_ID"));
                    pro.setBiddingAmount(rs.getDouble("Bidding_Amount"));
                    pro.setPhone(rs.getString("phone_num"));
                    return pro;
                }
            }
        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
        }
        return null;
    }

    public ArrayList<products> getAllproducts() {
        ArrayList<products> listpro = new ArrayList<>();
        String query = "SELECT * FROM mybids";
        try (Connection conn = DBConnect.getConnection();
             PreparedStatement preparedStatement = conn.prepareStatement(query);
             ResultSet rs = preparedStatement.executeQuery()) {
            while (rs.next()) {
                Model.products pro = new Model.products();
                pro.setProductid(rs.getString("product_ID"));
                pro.setBiddingAmount(rs.getDouble("Bidding_Amount"));
                pro.setPhone(rs.getString("phone_num"));
                listpro.add(pro);
            }
        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
        }
        return listpro;
    }

    public void updateBid(Model.products pro) {
        String query = "UPDATE mybids SET Bidding_Amount = ?, phone_num = ? WHERE product_ID = ?";
        try (Connection conn = DBConnect.getConnection();
             PreparedStatement preparedStatement = conn.prepareStatement(query)) {
            preparedStatement.setDouble(1, pro.getBiddingAmount());
            preparedStatement.setString(2, pro.getPhone());
            preparedStatement.setString(3, pro.getProductid());
            preparedStatement.executeUpdate();
        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
        }
    }
    
    public void deleteBid(Model.products pro) {
    	try {
    		String query = "Delete from mybids where phone_num = '"+pro.getPhone()+"'";
    		
    		Statement statement = DBConnect.getConnection().createStatement();
    		statement.executeUpdate(query);
			
		} catch (Exception e) {
			e.printStackTrace();
			// TODO: handle exception
		}
    }
    
    
    
}


