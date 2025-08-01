package Servlet;

import java.io.IOException;
import java.util.ArrayList;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import Model.products;
import Services.BidServices;

@WebServlet("/TotalBidServ")
public class TotalBidServ extends HttpServlet {
    private static final long serialVersionUID = 1L;

    public TotalBidServ() {
        super();
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.getWriter().append("Served at: ").append(request.getContextPath());
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        BidServices service = new BidServices();
        ArrayList<products> allproductList = service.getAllproducts(); // Use a more descriptive variable name
        request.setAttribute("products", allproductList); // Set the products in the request
        RequestDispatcher dispatcher = request.getRequestDispatcher("TotalBids.jsp"); // Correct JSP file name
        dispatcher.forward(request, response);
    }
}
