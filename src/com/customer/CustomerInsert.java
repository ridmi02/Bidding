package com.customer;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;


@WebServlet("/CustomerInsert")
public class CustomerInsert extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    

	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
	
		String fname = request.getParameter("firstName");
		String Lname = request.getParameter("lastName");
		String ContNO = request.getParameter("contactNo");
		String Acctype = request.getParameter("userType");
		String email = request.getParameter("email");
		String password = request.getParameter("password");
		
		boolean istrue;
		
		istrue = CustomerDButil.insertcustinfo(fname, Lname, ContNO, Acctype, email, password);
		if (istrue == true) {
			RequestDispatcher dis = request.getRequestDispatcher("homepage.jsp");
			dis.forward(request, response);	
		}
		else {
			RequestDispatcher dis2 = request.getRequestDispatcher("register.jsp");
			dis2.forward(request, response);	

		}
		
	}

}
