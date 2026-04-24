import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class singletonExemple {

    private static singletonExemple instancia;
    private Connection conexao;

    private static final String URL = "jdbc:mysql://localhost:3306/bancosingleton";
    private static final String USER = "root";
    private static final String PASSWORD = "DB_PASSWORD";

    // Construtor privado
    private singletonExemple() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            conexao = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("conexão com o banco criada");
        } catch (Exception e) {
            throw new RuntimeException("erro ao conectar no banco", e);
        }
    }

    public static singletonExemple getInstancia() {
        if (instancia == null) {
            instancia = new singletonExemple();
        }
        return instancia;
    }

    public Connection getConexao() {
        return conexao;
    }
}