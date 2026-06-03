package adoteumamigoController;

import java.io.*;
import java.sql.SQLException;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/ExcluirAnimalServlet")
public class ExcluirAnimalServlet extends HttpServlet {
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        int id = Integer.parseInt(request.getParameter("id"));
        
        try {
            adoteumamigoDAO.AnimalDAO dao = new adoteumamigoDAO.AnimalDAO();
            dao.excluirAnimal(id);
            
            response.sendRedirect("MenuTutorServlet");
            
        } catch (SQLException e) {
            response.sendRedirect("MenuTutorServlet?erro=true");
        }
    }
}