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


@WebServlet("/checkbidServ")
public class checkbidServ extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    
    public checkbidServ() {
        super();
    }

	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		response.getWriter().append("Served at: ").append(request.getContextPath());
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        products pro = new products();
        pro.setProductid(request.getParameter("productID")); // Set product ID
        pro.setPhone(request.getParameter("phone")); // Set phone number

		BidServices service = new BidServices();
		boolean status = service.validate(pro);
		
		if(status) {
			products addedPro = service.getOne(pro);
			RequestDispatcher dispatcher = request.getRequestDispatcher("AllBids.jsp");
			request.setAttribute("products", addedPro);
			dispatcher.forward(request, response);
		}else {
			RequestDispatcher dispatcher = request.getRequestDispatcher("checkbid.jsp");
			dispatcher.forward(request, response);

			
		}
		
		
	}

}
