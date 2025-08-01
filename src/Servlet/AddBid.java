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

@WebServlet("/AddBid")
public class AddBid extends HttpServlet {
    private static final long serialVersionUID = 1L;

    public AddBid() {
        super();
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.getWriter().append("Served at: ").append(request.getContextPath());
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        products pro = new products();

        pro.setProductid(request.getParameter("productID")); 
        pro.setBiddingAmount(Double.parseDouble(request.getParameter("BiddingAmount"))); 
        pro.setPhone(request.getParameter("phone"));
        BidServices service = new BidServices();
        service.regBid(pro);
        
        RequestDispatcher dispatcher = request.getRequestDispatcher("DashBoard.jsp");
        
        dispatcher.forward(request, response);       
                
    }
}
