package sistemacontrolevendas;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import javax.swing.JOptionPane;

public class ClienteDAO {

    public void cadastrarCliente(Cliente cliente) {
        String sql = "INSERT INTO clientes (nome, telefone, email) VALUES (?, ?, ?)";

        Connection conn = new ConexaoDAO().conectar();

        try {
            PreparedStatement prep = conn.prepareStatement(sql);
            prep.setString(1, cliente.getNome());
            prep.setString(2, cliente.getTelefone());
            prep.setString(3, cliente.getEmail());

            prep.execute();
            prep.close();
            conn.close();

            JOptionPane.showMessageDialog(null, "Cliente cadastrado no banco com sucesso!");

        } catch (Exception erro) {
            JOptionPane.showMessageDialog(null, "Erro ao cadastrar cliente: " + erro.getMessage());
        }
    }

    public ArrayList<Cliente> listarClientes() {
        String sql = "SELECT * FROM clientes";
        ArrayList<Cliente> lista = new ArrayList<>();

        Connection conn = new ConexaoDAO().conectar();

        try {
            PreparedStatement prep = conn.prepareStatement(sql);
            ResultSet resultado = prep.executeQuery();

            while (resultado.next()) {
                Cliente cliente = new Cliente();

                cliente.setId(resultado.getInt("id"));
                cliente.setNome(resultado.getString("nome"));
                cliente.setTelefone(resultado.getString("telefone"));
                cliente.setEmail(resultado.getString("email"));

                lista.add(cliente);
            }

            resultado.close();
            prep.close();
            conn.close();

        } catch (Exception erro) {
            JOptionPane.showMessageDialog(null, "Erro ao listar clientes: " + erro.getMessage());
        }

        return lista;
    }
}