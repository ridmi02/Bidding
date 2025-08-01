package Servlet;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import Model.products;
import Services.BidServices;


@WebServlet("/deleteServ")
public class deleteServ extends HttpServlet {
	private static final long serialVersionUID = 1L;
       

    public deleteServ() {
        super();
    }


	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		response.getWriter().append("Served at: ").append(request.getContextPath());
	}


	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		products pro = new products();
		pro.setPhone(request.getParameter("phone"));
		
		BidServices service = new BidServices();
		service.deleteBid(pro);
		
		RequestDispatcher dispatcher = request.getRequestDispatcher("TotalBidServ");
 
		dispatcher.forward(request, response);
	}

}
