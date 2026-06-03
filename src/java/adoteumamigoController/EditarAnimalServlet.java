package adoteumamigoController;

import java.io.*;
import java.math.BigDecimal;
import java.sql.SQLException;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import adoteumamigoDAO.AnimalDAO;
import adoteumamigoModel.Animal;

@WebServlet("/EditarAnimalServlet")
public class EditarAnimalServlet extends HttpServlet {
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        int id = Integer.parseInt(request.getParameter("id"));
        
        try {
            AnimalDAO dao = new AnimalDAO();
            Animal animal = dao.buscarAnimalPorId(id);
            
            request.setAttribute("animal", animal);
            RequestDispatcher dispatcher = request.getRequestDispatcher("editarAnimal.jsp");
            dispatcher.forward(request, response);
            
        } catch (SQLException e) {
            response.sendRedirect("MenuTutorServlet");
        }
    }
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        try {
            Animal animal = new Animal();
            animal.setId(Integer.parseInt(request.getParameter("id")));
            animal.setIdTutor((Integer) request.getSession().getAttribute("usuarioId"));
            animal.setSexo(request.getParameter("sexo"));
            animal.setIdade(Integer.parseInt(request.getParameter("idade")));
            animal.setRaca(request.getParameter("raca"));
            animal.setPeso(new BigDecimal(request.getParameter("peso")));
            animal.setEspecie(request.getParameter("especie"));
            animal.setDescricao(request.getParameter("descricao"));
            animal.setImagemUrl(request.getParameter("imagem_url"));
            animal.setStatus(request.getParameter("status"));
            
            AnimalDAO dao = new AnimalDAO();
            dao.atualizarAnimal(animal);
            
            response.sendRedirect("MenuTutorServlet");
            
        } catch (SQLException | NumberFormatException e) {
            response.sendRedirect("MenuTutorServlet?erro=true");
        }
    }
}