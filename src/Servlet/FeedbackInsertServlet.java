package Servlet;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;


import Model.BiddingModel;

import Services.FeedbackServices;



@WebServlet("/FeedbackInsertServlet")
public class FeedbackInsertServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		BiddingModel BM = new BiddingModel();
		// Set contact details from form input
		BM.setName(request.getParameter("name"));
		BM.setEmail(request.getParameter("email"));
		BM.setMessage(request.getParameter("message"));
        
		FeedbackServices service = new FeedbackServices();
        
        // Insert data and check if it was successful
        boolean isInserted = false;
        try {
            isInserted = service.Create(BM);
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }

        if (isInserted) {
            // Success message
            request.setAttribute("successMessage", "Message sent successfully!");
        } else {
            // Error message
            request.setAttribute("errorMessage", "Message failed. Please try again.");
        }

        // Forward back to a page (e.g., home page)
        RequestDispatcher dis = request.getRequestDispatcher("insertmsg.jsp");
        dis.forward(request, response);
	}

}
