package adoteumamigoDAO;

import java.sql.*;
import adoteumamigoModel.Tutor;
import adoteumamigoUtil.ConexaoDB;

public class TutorDAO {
    
    // Método de login - busca por email e senha
    public Tutor buscarPorEmailSenha(String email, String senha) throws SQLException {
        String sql = "SELECT * FROM tutor WHERE email = ?";
        
        try (Connection conn = ConexaoDB.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, email);
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                String senhaDoBanco = rs.getString("senha");
                
                // Verifica a senha
                if (senha.equals(senhaDoBanco)) {
                    Tutor tutor = new Tutor();
                    tutor.setId(rs.getInt("id"));
                    tutor.setNome(rs.getString("nome"));
                    tutor.setEmail(rs.getString("email"));
                    tutor.setTelefone(rs.getString("telefone"));
                    tutor.setCpf(rs.getString("cpf"));
                    tutor.setEstado(rs.getString("estado"));
                    tutor.setSenha(senhaDoBanco);
                    return tutor;
                }
            }
            return null; // não encontrou
        }
    }
    
    // Método para buscar por ID
    public Tutor buscarPorId(int id) throws SQLException {
        String sql = "SELECT * FROM tutor WHERE id = ?";
        
        try (Connection conn = ConexaoDB.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                Tutor tutor = new Tutor();
                tutor.setId(rs.getInt("id"));
                tutor.setNome(rs.getString("nome"));
                tutor.setEmail(rs.getString("email"));
                tutor.setTelefone(rs.getString("telefone"));
                tutor.setCpf(rs.getString("cpf"));
                tutor.setEstado(rs.getString("estado"));
                return tutor;
            }
            return null;
        }
    }
    
    // Método para cadastrar novo tutor
    public boolean cadastrar(Tutor tutor) throws SQLException {
        String sql = "INSERT INTO tutor (nome, telefone, email, senha, cpf, estado) VALUES (?, ?, ?, ?, ?, ?)";
        
        try (Connection conn = ConexaoDB.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            
            stmt.setString(1, tutor.getNome());
            stmt.setString(2, tutor.getTelefone());
            stmt.setString(3, tutor.getEmail());
            stmt.setString(4, tutor.getSenha());
            stmt.setString(5, tutor.getCpf());
            stmt.setString(6, tutor.getEstado());
            
            int affectedRows = stmt.executeUpdate();
            
            if (affectedRows > 0) {
                // Pega o ID gerado automaticamente
                ResultSet rs = stmt.getGeneratedKeys();
                if (rs.next()) {
                    tutor.setId(rs.getInt(1));
                }
                return true;
            }
            return false;
        }
    }
}