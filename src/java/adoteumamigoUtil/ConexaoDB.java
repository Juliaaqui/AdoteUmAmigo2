package adoteumamigoUtil;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexaoDB {
    
    private static final String URL = "jdbc:mysql://localhost:3306/AdoteUmAmigo";
    private static final String USUARIO = "meu_usuario";
    private static final String SENHA = "minha_senha";  
    public static Connection getConexao() throws SQLException {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            return DriverManager.getConnection(URL, USUARIO, SENHA);
        } catch (ClassNotFoundException e) {
            throw new SQLException("Driver MySQL não encontrado!", e);
        }
    }

    public static Connection getConnection() {
        throw new UnsupportedOperationException("Not supported yet."); 
    }
}