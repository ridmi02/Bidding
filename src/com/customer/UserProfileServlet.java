package com.customer;

import java.io.IOException;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;


@WebServlet("/UserProfileServlet")
public class UserProfileServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       	
						
	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

		
HttpSession session = request.getSession(false);
        
        if (session != null && session.getAttribute("email") != null) {
            String email = (String) session.getAttribute("email");

            // Fetch customer details using the email
            List<customer> customerList = CustomerDButil.getcustomer(email);
            
            // Pass the customer list to the JSP
            request.setAttribute("customer", customerList);

            // Forward to the user profile page
            RequestDispatcher dispatcher = request.getRequestDispatcher("userprofile.jsp");
            dispatcher.forward(request, response);
        } else {
            // If no session or email, redirect to login page
            RequestDispatcher dispatcher = request.getRequestDispatcher("login.jsp");
            dispatcher.forward(request, response);
        }
		
		
	}

	
	
	
	
	
	
	
	
	
	
	

}
