package adoteumamigoDAO;


import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import adoteumamigoModel.Animal;
import adoteumamigoUtil.ConexaoAnimalDB;

public class AnimalDAO {
    
    public void cadastrarAnimal(Animal animal) throws SQLException {
        String sql = "INSERT INTO animal (id_tutor, sexo, idade, raca, peso, especie, descricao, imagem_url, status) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
        
        try (Connection conn = ConexaoAnimalDB.getConexaoAnimal();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, animal.getIdTutor());
            stmt.setString(2, animal.getSexo());
            stmt.setInt(3, animal.getIdade());
            stmt.setString(4, animal.getRaca());
            stmt.setBigDecimal(5, animal.getPeso());
            stmt.setString(6, animal.getEspecie());
            stmt.setString(7, animal.getDescricao());
            stmt.setString(8, animal.getImagemUrl());
            stmt.setString(9, animal.getStatus());
            
            stmt.executeUpdate();
        }
    }
    
    public List<Animal> listarAnimaisPorTutor(int idTutor) throws SQLException {
        List<Animal> animais = new ArrayList<>();
        String sql = "SELECT * FROM animal WHERE id_tutor = ? ORDER BY id DESC";
        
        try (Connection conn = ConexaoAnimalDB.getConexaoAnimal();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, idTutor);
            ResultSet rs = stmt.executeQuery();
            
            while (rs.next()) {
                Animal animal = new Animal();
                animal.setId(rs.getInt("id"));
                animal.setIdTutor(rs.getInt("id_tutor"));
                animal.setSexo(rs.getString("sexo"));
                animal.setIdade(rs.getInt("idade"));
                animal.setRaca(rs.getString("raca"));
                animal.setPeso(rs.getBigDecimal("peso"));
                animal.setEspecie(rs.getString("especie"));
                animal.setDescricao(rs.getString("descricao"));
                animal.setImagemUrl(rs.getString("imagem_url"));
                animal.setStatus(rs.getString("status"));
                animais.add(animal);
            }
        }
        return animais;
    }
    

    public Animal buscarAnimalPorId(int id) throws SQLException {
        String sql = "SELECT * FROM animal WHERE id = ?";
        
        try (Connection conn = ConexaoAnimalDB.getConexaoAnimal();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                Animal animal = new Animal();
                animal.setId(rs.getInt("id"));
                animal.setIdTutor(rs.getInt("id_tutor"));
                animal.setSexo(rs.getString("sexo"));
                animal.setIdade(rs.getInt("idade"));
                animal.setRaca(rs.getString("raca"));
                animal.setPeso(rs.getBigDecimal("peso"));
                animal.setEspecie(rs.getString("especie"));
                animal.setDescricao(rs.getString("descricao"));
                animal.setImagemUrl(rs.getString("imagem_url"));
                animal.setStatus(rs.getString("status"));
                return animal;
            }
        }
        return null;
    }

    public void atualizarAnimal(Animal animal) throws SQLException {
        String sql = "UPDATE animal SET sexo=?, idade=?, raca=?, peso=?, especie=?, descricao=?, imagem_url=?, status=? WHERE id=?";
        
        try (Connection conn = ConexaoAnimalDB.getConexaoAnimal();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, animal.getSexo());
            stmt.setInt(2, animal.getIdade());
            stmt.setString(3, animal.getRaca());
            stmt.setBigDecimal(4, animal.getPeso());
            stmt.setString(5, animal.getEspecie());
            stmt.setString(6, animal.getDescricao());
            stmt.setString(7, animal.getImagemUrl());
            stmt.setString(8, animal.getStatus());
            stmt.setInt(9, animal.getId());
            
            stmt.executeUpdate();
        }
    }

    public void excluirAnimal(int id) throws SQLException {
        String sql = "DELETE FROM animal WHERE id = ?";
        
        try (Connection conn = ConexaoAnimalDB.getConexaoAnimal();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, id);
            stmt.executeUpdate();
        }
    }
}