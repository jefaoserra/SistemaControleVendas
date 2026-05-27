package sistemacontrolevendas;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;

public class PainelConsultaVendas extends JPanel {

    private JTextField campoBuscar;
    private JTextField campoCliente;
    private JTextField campoProduto;
    private JTextField campoDataInicial;
    private JTextField campoDataFinal;
    private JTable tabelaConsulta;
    private DefaultTableModel modeloTabela;

    public PainelConsultaVendas() {
        setLayout(new BorderLayout());
        setBackground(new Color(245, 247, 250));
        criarComponentes();
        listarVendas();
    }

    private void criarComponentes() {
        JLabel titulo = new JLabel("CONSULTA DE VENDAS");
        titulo.setFont(new Font("Arial", Font.BOLD, 22));
        titulo.setBorder(BorderFactory.createEmptyBorder(25, 30, 15, 0));

        JPanel painelFiltros = new JPanel(new GridBagLayout());
        painelFiltros.setBackground(Color.WHITE);
        painelFiltros.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(220, 220, 220)),
                BorderFactory.createEmptyBorder(20, 20, 20, 20)
        ));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        campoBuscar = new JTextField();
        campoCliente = new JTextField();
        campoProduto = new JTextField();
        campoDataInicial = new JTextField();
        campoDataFinal = new JTextField();

        adicionarCampo(painelFiltros, gbc, "Buscar por Código", campoBuscar, 0, 0);
        adicionarCampo(painelFiltros, gbc, "Filtrar por Cliente", campoCliente, 1, 0);
        adicionarCampo(painelFiltros, gbc, "Filtrar por Produto", campoProduto, 0, 1);
        adicionarCampo(painelFiltros, gbc, "Data Inicial", campoDataInicial, 1, 1);
        adicionarCampo(painelFiltros, gbc, "Data Final", campoDataFinal, 0, 2);

        JButton btnPesquisar = criarBotao("Pesquisar", new Color(25, 118, 210));
        JButton btnAtualizar = criarBotao("Atualizar", new Color(46, 125, 50));
        JButton btnLimpar = criarBotao("Limpar Filtros", new Color(90, 90, 90));

        JPanel painelBotoes = new JPanel(new FlowLayout(FlowLayout.LEFT));
        painelBotoes.setBackground(Color.WHITE);
        painelBotoes.add(btnPesquisar);
        painelBotoes.add(btnAtualizar);
        painelBotoes.add(btnLimpar);

        gbc.gridx = 1;
        gbc.gridy = 5;
        gbc.gridwidth = 1;
        painelFiltros.add(painelBotoes, gbc);

        modeloTabela = new DefaultTableModel(
                new Object[]{"Código", "Cliente", "Produto", "Quantidade", "Valor Unitário", "Valor Total", "Data da Venda"}, 0
        );

        tabelaConsulta = new JTable(modeloTabela);
        JScrollPane scroll = new JScrollPane(tabelaConsulta);

        JPanel painelCentro = new JPanel(new BorderLayout(10, 10));
        painelCentro.setBackground(new Color(245, 247, 250));
        painelCentro.setBorder(BorderFactory.createEmptyBorder(0, 30, 30, 30));
        painelCentro.add(painelFiltros, BorderLayout.NORTH);
        painelCentro.add(scroll, BorderLayout.CENTER);

        add(titulo, BorderLayout.NORTH);
        add(painelCentro, BorderLayout.CENTER);

        btnPesquisar.addActionListener(e -> pesquisarNaTabela());
        btnAtualizar.addActionListener(e -> listarVendas());
        btnLimpar.addActionListener(e -> limparFiltros());
    }

    private void adicionarCampo(JPanel painel, GridBagConstraints gbc, String label, JComponent campo, int coluna, int linha) {
        gbc.gridx = coluna;
        gbc.gridy = linha * 2;
        gbc.gridwidth = 1;

        JLabel lbl = new JLabel(label);
        lbl.setFont(new Font("Arial", Font.BOLD, 13));
        painel.add(lbl, gbc);

        gbc.gridy = linha * 2 + 1;
        campo.setPreferredSize(new Dimension(280, 32));
        painel.add(campo, gbc);
    }

    private JButton criarBotao(String texto, Color cor) {
        JButton botao = new JButton(texto);
        botao.setBackground(cor);
        botao.setForeground(Color.WHITE);
        botao.setFocusPainted(false);
        return botao;
    }

    private void listarVendas() {
        modeloTabela.setRowCount(0);

        VendaDAO dao = new VendaDAO();
        ArrayList<Venda> lista = dao.listarVendas();

        for (Venda venda : lista) {
            modeloTabela.addRow(new Object[]{
                    venda.getId(),
                    venda.getNomeCliente(),
                    venda.getNomeProduto(),
                    venda.getQuantidade(),
                    venda.getValorUnitario(),
                    venda.getValorTotal(),
                    venda.getDataVenda()
            });
        }
    }

    private void pesquisarNaTabela() {
        listarVendas();

        String buscaCodigo = campoBuscar.getText().trim().toLowerCase();
        String buscaCliente = campoCliente.getText().trim().toLowerCase();
        String buscaProduto = campoProduto.getText().trim().toLowerCase();

        for (int i = modeloTabela.getRowCount() - 1; i >= 0; i--) {
            String codigo = modeloTabela.getValueAt(i, 0).toString().toLowerCase();
            String cliente = modeloTabela.getValueAt(i, 1).toString().toLowerCase();
            String produto = modeloTabela.getValueAt(i, 2).toString().toLowerCase();

            boolean manterLinha = true;

            if (!buscaCodigo.isEmpty() && !codigo.contains(buscaCodigo)) {
                manterLinha = false;
            }

            if (!buscaCliente.isEmpty() && !cliente.contains(buscaCliente)) {
                manterLinha = false;
            }

            if (!buscaProduto.isEmpty() && !produto.contains(buscaProduto)) {
                manterLinha = false;
            }

            if (!manterLinha) {
                modeloTabela.removeRow(i);
            }
        }

        JOptionPane.showMessageDialog(this, "Pesquisa realizada.");
    }

    private void limparFiltros() {
        campoBuscar.setText("");
        campoCliente.setText("");
        campoProduto.setText("");
        campoDataInicial.setText("");
        campoDataFinal.setText("");
        listarVendas();
    }
}