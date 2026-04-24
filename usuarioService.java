import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

public class usuarioService {

    public void listarUsuarios() {

        try {
            Connection conn = singletonExemple.getInstancia().getConexao();

            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT id, nome FROM usuarios");

            while (rs.next()) {
                int id = rs.getInt("id");
                String nome = rs.getString("nome");

                System.out.println("ID: " + id + " | Nome: " + nome);
            }

            rs.close();
            stmt.close();

        } catch (Exception e) {
            System.out.println("Erro ao listar usuários:");
            e.printStackTrace();
        }
    }
}