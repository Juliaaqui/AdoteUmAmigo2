package adoteumamigoController;

import java.io.*;
import java.sql.*;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import adoteumamigoUtil.ConexaoDB;  
import adoteumamigoDAO.TutorDAO;
import adoteumamigoModel.Tutor;

@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String email = request.getParameter("email");
        String senha = request.getParameter("password");

        try {
            TutorDAO tutorDAO = new TutorDAO();
            Tutor tutor = tutorDAO.buscarPorEmailSenha(email, senha);
            
            if (tutor != null) {
                HttpSession session = request.getSession();
                session.setAttribute("usuarioId", tutor.getId());
                session.setAttribute("usuarioNome", tutor.getNome());
                response.sendRedirect("menuTutor.jsp");
            } else {
                response.sendRedirect("loginRegistrar.html?erro=invalido");
            }
        } catch (SQLException e) {
            response.sendRedirect("loginRegistrar.html?erro=banco");
        }
    }
}