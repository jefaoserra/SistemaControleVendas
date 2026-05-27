package sistemacontrolevendas;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexaoDAO {

private static final String URL = "jdbc:mysql://localhost:3306/sistema_controle_vendas?useTimezone=true&serverTimezone=UTC";    private static final String USUARIO = "root";
    private static final String SENHA = "724460";

    public Connection conectar() {
        Connection conexao = null;

        try {
            conexao = DriverManager.getConnection(URL, USUARIO, SENHA);
            System.out.println("Conexão realizada com sucesso!");
        } catch (SQLException erro) {
            System.out.println("Erro ao conectar com o banco: " + erro.getMessage());
        }

        return conexao;
    }
}