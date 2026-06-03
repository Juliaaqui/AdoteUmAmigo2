package adoteumamigoController;

import java.io.*;
import java.math.BigDecimal;
import java.sql.SQLException;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import adoteumamigoDAO.AnimalDAO;
import adoteumamigoModel.Animal;

@WebServlet("/CadastrarAnimalServlet")
public class CadastrarAnimalServlet extends HttpServlet {
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        HttpSession session = request.getSession();
        Integer idTutor = (Integer) session.getAttribute("usuarioId");
        
        if (idTutor == null) {
            response.sendRedirect("loginRegistrar.html");
            return;
        }
        
        try {
            Animal animal = new Animal();
            animal.setIdTutor(idTutor);
            animal.setSexo(request.getParameter("sexo"));
            animal.setIdade(Integer.parseInt(request.getParameter("idade")));
            animal.setRaca(request.getParameter("raca"));
            animal.setPeso(new BigDecimal(request.getParameter("peso")));
            animal.setEspecie(request.getParameter("especie"));
            animal.setDescricao(request.getParameter("descricao"));
            animal.setImagemUrl(request.getParameter("imagem_url"));
            animal.setStatus(request.getParameter("status"));
            
            AnimalDAO dao = new AnimalDAO();
            dao.cadastrarAnimal(animal);
            
            response.sendRedirect("MenuTutorServlet");
            
        } catch (SQLException | NumberFormatException e) {
            response.sendRedirect("cadastrarAnimal.html?erro=true");
        }
    }
}