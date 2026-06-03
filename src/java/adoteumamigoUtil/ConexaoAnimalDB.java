package adoteumamigoUtil;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexaoAnimalDB {
    
    private static final String URL = "jdbc:mysql://localhost:3306/AdoteUmAmigo";
    private static final String USUARIO = "meu_usuario";
    private static final String SENHA = "minha_senha";
    

    public static Connection getConexaoAnimal() throws SQLException {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            System.out.println("✅ Conexão com banco de ANIMAIS estabelecida!");
            return DriverManager.getConnection(URL, USUARIO, SENHA);
        } catch (ClassNotFoundException e) {
            System.err.println("❌ Driver MySQL não encontrado para ANIMAIS!");
            throw new SQLException("Driver MySQL não encontrado!", e);
        }
    }
    
    public static void fecharConexao(Connection conn) {
        if (conn != null) {
            try {
                conn.close();
                System.out.println("🔌 Conexão de ANIMAIS fechada.");
            } catch (SQLException e) {
                System.err.println("Erro ao fechar conexão: " + e.getMessage());
            }
        }
    }
}