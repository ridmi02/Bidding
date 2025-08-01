package com.customer;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;


@WebServlet("/loginServlet")
public class loginServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	    
	    PrintWriter out = response.getWriter();
	    response.setContentType("text/html"); 
	    
	    String email = request.getParameter("email");
	    String pwd = request.getParameter("password");
	    String AcType = request.getParameter("role");

	    boolean valid;
	    
	    valid = CustomerDButil.validate(email, pwd, AcType);
	    
	    if (valid) {
	    	
	    	HttpSession session = request.getSession();

	    	session.setAttribute("email", email);
	    	session.setAttribute("role", AcType);

	    	
	    	
	        // Redirect based on account type
	        if (AcType.equals("seller")) {	        
	            RequestDispatcher dis3 = request.getRequestDispatcher("shenuka.jsp"); // Seller page
	            dis3.forward(request, response);
	            
	        } else if (AcType.equals("buyer")) {
	        	
	            RequestDispatcher dis3 = request.getRequestDispatcher("DashBoard.jsp"); // Buyer page
	            dis3.forward(request, response);
	        }
	    } else {
	        // Return an error message if login is invalid
	        out.println("<script type='text/javascript'>");
	        out.println("alert('Your username or password is incorrect!');");
	        out.println("location='login.jsp';");
	        out.println("</script>");
	    }
	}
}
