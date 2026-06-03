package adoteumamigoController;

import java.io.*;
import java.sql.SQLException;
import java.util.List;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import adoteumamigoDAO.AnimalDAO;
import adoteumamigoModel.Animal;

@WebServlet("/MenuTutorServlet")
public class MenuTutorServlet extends HttpServlet {
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        HttpSession session = request.getSession();
        Integer idTutor = (Integer) session.getAttribute("usuarioId");
        
        if (idTutor == null) {
            response.sendRedirect("loginRegistrar.html");
            return;
        }
        
        try {
            AnimalDAO dao = new AnimalDAO();
            List<Animal> animais = dao.listarAnimaisPorTutor(idTutor);
            
            request.setAttribute("animais", animais);
            RequestDispatcher dispatcher = request.getRequestDispatcher("menuTutor.jsp");
            dispatcher.forward(request, response);
            
        } catch (SQLException e) {
            response.sendRedirect("erro.html");
        }
    }
}