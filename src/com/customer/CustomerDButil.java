package com.customer;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.sql.Connection;
import java.sql.ResultSet;


public class CustomerDButil {

	
	private static Connection con = null;
	private static Statement stmt = null;
	private static ResultSet rs = null;

	public static boolean insertcustinfo(String fnmae,String lname,String ContNo, String Acctype, String email, String pswd) {
				
		boolean isSuccess = false;
			
		try {
			
			con = DBConnect.getconnection();
			stmt = con.createStatement();
			
			String sql = "INSERT INTO customers values(0,'"+fnmae+"','"+lname+"','"+ContNo+"','"+Acctype+"','"+email+"','"+pswd+"' )";
			
			int rs = stmt.executeUpdate(sql);
		
			if(rs > 0) {
				isSuccess = true;	
			}
			else {
				isSuccess = false;
			}
			
		}
		catch(Exception e) {
			
			e.printStackTrace();
		}
		
		
		return isSuccess;
	}
	
	public static boolean validate(String email, String pswd, String A_type) {
		
		boolean isSuccess = false;
		
		try {
			con = DBConnect.getconnection();
			stmt = con.createStatement();
			
			String sql = "select * from customers where email ='"+email+"' and password = '"+pswd+"'and AccType= '"+A_type+"'";
			
			rs = stmt.executeQuery(sql); 
			
			if(rs.next()) {
				isSuccess = true;
			}
			else {
				isSuccess = false;
			}
			
		}
		catch(Exception e){
			e.printStackTrace();
		}
		
		
		
		return isSuccess;
	}
	
public static List<customer> getcustomer(String email){
	    

		ArrayList<customer> customer = new ArrayList<customer>();
		
		try {
			con = DBConnect.getconnection();
			stmt = con.createStatement();
			
	        String sql = "SELECT * FROM customers WHERE email = '" + email + "'";
			rs = stmt.executeQuery(sql);
			
			while(rs.next()) {
				
				int id = rs.getInt("userid");
				String fname = rs.getString("Firstname");
				String lanme = rs.getString("Lastname");
				String ConNo = rs.getString("Contactno");
				String Actype = rs.getString("AccType");
				String Email = rs.getString("email");
				String pswd = rs.getString("password");

				customer cus = new customer(id, fname, lanme, ConNo, Actype, Email, pswd);
				customer.add(cus);
			}
			
			
		}catch(Exception e) {
			e.printStackTrace();
		}
		
		return customer;
		
		
	}



public static List<customer> CustomerDelete(String id){
    

	ArrayList<customer> customer = new ArrayList<customer>();
	
	try {
		con = DBConnect.getconnection();
		stmt = con.createStatement();
		
        String sql = "SELECT * FROM customers WHERE email = '"+id+"'";
		rs = stmt.executeQuery(sql);
		
		while(rs.next()) {
			
			int Uid = rs.getInt("userid");
			String fname = rs.getString("Firstname");
			String lanme = rs.getString("Lastname");
			String ConNo = rs.getString("Contactno");
			String Actype = rs.getString("AccType");
			String Email = rs.getString("email");
			String pswd = rs.getString("password");

			customer cus = new customer(Uid, fname, lanme, ConNo, Actype, Email, pswd);
			customer.add(cus);
		}
		
		
	}catch(Exception e) {
		e.printStackTrace();
	}
	
	return customer;
	
	
}



	public static boolean updateprofile (String id,String fname, String lname, String contactno, String Acctype, String email, String pswd) {
		
		boolean isSuccess = false ;
		
		try {
			
			con = DBConnect.getconnection();
			stmt = con.createStatement();
			
			
			String sql = "update customers set Firstname ='"+fname+"', Lastname='"+lname+"', Contactno='"+contactno+"', email ='"+email+"', password='"+pswd+"'"
					+ "where userid ='"+id+"'";
			
			int rs = stmt.executeUpdate(sql);
			
			if (rs>0) {
				isSuccess=true;
				
			}
			else {
				isSuccess=false;
			}
			
			
		}catch(Exception e) {
			e.printStackTrace();
		}
		
		
		
		return isSuccess;
		
	}
	
	public static boolean deleteCustomer (String id) {
		
		boolean isSuccess = false ;

		
		
		try {
			
			con = DBConnect.getconnection();
			stmt = con.createStatement();
			
			String sql = "delete from customers where userid = '"+id+"'";
			
			int rs = stmt.executeUpdate(sql);
			
			if(rs>0){
				
				isSuccess =true;
			}
			else{
					isSuccess =false;
				}
	
		}catch(Exception e) {
			e.printStackTrace();
			
		}
		
		return isSuccess;
	}
	
	
	
	
	
	
}
