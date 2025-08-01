package com.customer;

import java.io.IOException;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;


@WebServlet("/DeleteCustomer")
public class DeleteCustomer extends HttpServlet {
	private static final long serialVersionUID = 1L;

	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		
		String id = request.getParameter("userid");
		
		boolean isTrue = CustomerDButil.deleteCustomer(id);
		
		if(isTrue==true) {
			
			RequestDispatcher dis = request.getRequestDispatcher("register.jsp");
			dis.forward(request, response);
		}
		
		
		else {
			
			 List<customer> CusDetails = CustomerDButil.CustomerDelete(id);
			 request.setAttribute("customer", CusDetails);
			 
			 RequestDispatcher dis = request.getRequestDispatcher("userprofile.jsp");
			 dis.forward(request, response);
			
			
			
		}
		
		
		
		
	}

}
