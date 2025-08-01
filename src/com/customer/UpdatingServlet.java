package com.customer;

import java.io.IOException;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/UpdatingServlet")
public class UpdatingServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
  
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		
		 String fname = request.getParameter("ufirstName");
		 String lname=request.getParameter("ulastName");
		 String ContNo = request.getParameter("ucontactno");
		 String email = request.getParameter("uemail");
		 String acctype = request.getParameter("accType");
		 String password = request.getParameter("upassword");
		 String  id = request.getParameter("userid");
		 
		 
		 boolean isTrue;
		 
		 isTrue = CustomerDButil.updateprofile(id, fname, lname, ContNo, acctype, email, password);
		 
		 if (isTrue == true) {
			 
			 List<customer> CusDetails = CustomerDButil.getcustomer(email);
			 request.setAttribute("customer", CusDetails);
			 
			 RequestDispatcher dis = request.getRequestDispatcher("userprofile.jsp");
			 dis.forward(request, response);
		 }
		 else {
			 RequestDispatcher dis = request.getRequestDispatcher("UpdateUserprofile.jsp");
			 dis.forward(request, response);
		 }
		
		
		
	}

}
