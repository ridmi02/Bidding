package onlineBiddingSystem;

import java.io.IOException;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/PrageethUpdateServlet")
public class PrageethUpdateServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // Retrieve parameters from the request
        String id = request.getParameter("id");
        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String telephone = request.getParameter("telephone");
        String contact_Reason = request.getParameter("contact_Reason");

        // Validate ID parameter
        if (id == null || id.trim().isEmpty()) {
            request.setAttribute("errorMessage", "Invalid ID. Please provide a valid product ID.");
            RequestDispatcher dispatcher = request.getRequestDispatcher("prageethWrong.jsp");
            dispatcher.forward(request, response);
            return;
        }

        // Attempt to update the data
        boolean isTrue = PrageethEShoppingController.updateData(id, name, email, telephone,contact_Reason);

        if (isTrue) {
            // Redirect to the listing page with a success message
            String alertMessage = "Data Update Successful";
            response.getWriter().println("<script>alert('" + alertMessage + "'); window.location.href='PrageethGetAllServlet';</script>");
        } else {
            // Forward to the error page if the update fails
            RequestDispatcher dispatcher = request.getRequestDispatcher("prageethWrong.jsp");
            dispatcher.forward(request, response);
        }
    }
}
