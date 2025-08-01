package com.customer;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;


@WebServlet("/logoutServet")
public class logoutServet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// Invalidate the session to log out the user
		 HttpSession session = request.getSession(false); // false means do not create a new session if it doesn't exist
	        if (session != null) {
	            session.invalidate();
	        }
	        // Redirect to login page after logout
	        response.sendRedirect("login.jsp");
	}


}
