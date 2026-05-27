package sistemacontrolevendas;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import javax.swing.JOptionPane;

public class VendaDAO {

    public void cadastrarVenda(Venda venda) {
        String sql = "INSERT INTO vendas (cliente_id, produto_id, quantidade, valor_unitario, valor_total) VALUES (?, ?, ?, ?, ?)";

        Connection conn = new ConexaoDAO().conectar();

        try {
            PreparedStatement prep = conn.prepareStatement(sql);
            prep.setInt(1, venda.getClienteId());
            prep.setInt(2, venda.getProdutoId());
            prep.setInt(3, venda.getQuantidade());
            prep.setDouble(4, venda.getValorUnitario());
            prep.setDouble(5, venda.getValorTotal());

            prep.execute();
            prep.close();
            conn.close();

            JOptionPane.showMessageDialog(null, "Venda cadastrada no banco com sucesso!");

        } catch (Exception erro) {
            JOptionPane.showMessageDialog(null, "Erro ao cadastrar venda: " + erro.getMessage());
        }
    }

    public ArrayList<Venda> listarVendas() {
        String sql = "SELECT vendas.id, clientes.nome AS cliente, produtos.nome AS produto, "
                + "vendas.quantidade, vendas.valor_unitario, vendas.valor_total, vendas.data_venda "
                + "FROM vendas "
                + "INNER JOIN clientes ON vendas.cliente_id = clientes.id "
                + "INNER JOIN produtos ON vendas.produto_id = produtos.id "
                + "ORDER BY vendas.id DESC";

        ArrayList<Venda> lista = new ArrayList<>();

        Connection conn = new ConexaoDAO().conectar();

        try {
            PreparedStatement prep = conn.prepareStatement(sql);
            ResultSet resultado = prep.executeQuery();

            while (resultado.next()) {
                Venda venda = new Venda();

                venda.setId(resultado.getInt("id"));
                venda.setNomeCliente(resultado.getString("cliente"));
                venda.setNomeProduto(resultado.getString("produto"));
                venda.setQuantidade(resultado.getInt("quantidade"));
                venda.setValorUnitario(resultado.getDouble("valor_unitario"));
                venda.setValorTotal(resultado.getDouble("valor_total"));
                venda.setDataVenda(resultado.getString("data_venda"));

                lista.add(venda);
            }

            resultado.close();
            prep.close();
            conn.close();

        } catch (Exception erro) {
            JOptionPane.showMessageDialog(null, "Erro ao listar vendas: " + erro.getMessage());
        }

        return lista;
    }
}