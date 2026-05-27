package sistemacontrolevendas;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import javax.swing.JOptionPane;

public class ProdutoDAO {

    public void cadastrarProduto(Produto produto) {
        String sql = "INSERT INTO produtos (nome, valor, quantidade, status) VALUES (?, ?, ?, ?)";

        Connection conn = new ConexaoDAO().conectar();

        try {
            PreparedStatement prep = conn.prepareStatement(sql);
            prep.setString(1, produto.getNome());
            prep.setDouble(2, produto.getValor());
            prep.setInt(3, produto.getQuantidade());
            prep.setString(4, produto.getStatus());

            prep.execute();
            prep.close();
            conn.close();

            JOptionPane.showMessageDialog(null, "Produto cadastrado no banco com sucesso!");

        } catch (Exception erro) {
            JOptionPane.showMessageDialog(null, "Erro ao cadastrar produto: " + erro.getMessage());
        }
    }

    public ArrayList<Produto> listarProdutos() {
        String sql = "SELECT * FROM produtos";
        ArrayList<Produto> lista = new ArrayList<>();

        Connection conn = new ConexaoDAO().conectar();

        try {
            PreparedStatement prep = conn.prepareStatement(sql);
            ResultSet resultado = prep.executeQuery();

            while (resultado.next()) {
                Produto produto = new Produto();

                produto.setId(resultado.getInt("id"));
                produto.setNome(resultado.getString("nome"));
                produto.setValor(resultado.getDouble("valor"));
                produto.setQuantidade(resultado.getInt("quantidade"));
                produto.setStatus(resultado.getString("status"));

                lista.add(produto);
            }

            resultado.close();
            prep.close();
            conn.close();

        } catch (Exception erro) {
            JOptionPane.showMessageDialog(null, "Erro ao listar produtos: " + erro.getMessage());
        }

        return lista;
    }
}