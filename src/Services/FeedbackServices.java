package Services;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import Controller.DBconnect;
import Model.BiddingModel;

public class FeedbackServices {
	//insert
	public Boolean Create(BiddingModel BM) throws ClassNotFoundException {
		  boolean result = false; // Initialize result to false
		    try {
		        // Get data from model
		        String name = BM.getName();
		        String email = BM.getEmail();
		        String message = BM.getMessage();
		       
		        // Establish the connection
		        DBconnect db = new DBconnect();
		        Connection conn = db.getConnection(); // Use Connection directly
		        String sql = "INSERT INTO feedback (name, email, message) VALUES (?, ?, ?)";
		        
		        // Use PreparedStatement to avoid SQL injection
		        PreparedStatement pstmt = conn.prepareStatement(sql);
		        pstmt.setString(1, name);
		        pstmt.setString(2, email);
		        pstmt.setString(3, message);
		      
		        int rowsAffected = pstmt.executeUpdate();
		        pstmt.close();

		        if (rowsAffected > 0) {
		            System.out.println("Data inserted successfully!");
		            result = true; // Insertion was successful
		        } else {
		            System.out.println("No rows affected. Insertion may have failed.");
		        }

		    } catch (SQLException e) {
		        e.printStackTrace();
		    } finally {
		        // Ensure the connection is closed if needed (not shown here)
		    }
		    return result; // Return the result indicating success or failure
		
	}
	
	//Read
	
		public List<BiddingModel> getAllUsers() throws ClassNotFoundException {
		    List<BiddingModel> userList = new ArrayList<>();
		    try (Connection conn = new DBconnect().getConnection()) {
		        String sql = "SELECT * FROM feedback";
		        PreparedStatement pstmt = conn.prepareStatement(sql);
		        ResultSet rs = pstmt.executeQuery();
		        while (rs.next()) {
		        	BiddingModel userModel = new BiddingModel();
		            userModel.setBiDID(rs.getInt("feedbackID"));
		            userModel.setName(rs.getString("name"));
		            userModel.setEmail(rs.getString("email"));
		            userModel.setMessage(rs.getString("message"));
		            
		            userList.add(userModel);
		        }
		    } catch (SQLException e) {
		        e.printStackTrace();
		    }
		    return userList;
		}
	
	
	//Update
	public void Update(BiddingModel BM) {
		try {
            // Example update query using the 'id' as the primary key
            DBconnect db = new DBconnect();
            String sql = "UPDATE feedback SET name=?, email=?, message=? WHERE feedbackID=?";
            
            PreparedStatement pstmt = db.getConnection().prepareStatement(sql);
            pstmt.setString(1, BM.getName());
            pstmt.setString(2, BM.getEmail());
            pstmt.setString(3, BM.getMessage());
            pstmt.setInt(4, BM.getBiDID());  // Assuming you have an id field in the model
            
            pstmt.executeUpdate();
            pstmt.close();
            System.out.println("Data updated successfully!");

        } catch (Exception e) {
            e.printStackTrace();
        }
	}
	
	//Delete
	public void Delete(int id) {
		 {
	        try {
	            // Delete data by 'id'
	            DBconnect db = new DBconnect();
	            String sql = "DELETE FROM feedback WHERE feedbackID=?";
	            
	            PreparedStatement pstmt = db.getConnection().prepareStatement(sql);
	            pstmt.setInt(1, id);
	            
	            pstmt.executeUpdate();
	            pstmt.close();
	            System.out.println("Data deleted successfully!");

	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	    
		
	}

	}
}
