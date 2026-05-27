package sistemacontrolevendas;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;

public class PainelVendas extends JPanel {

    private JTextField campoCodigo;
    private JTextField campoCliente;
    private JTextField campoProduto;
    private JTextField campoQuantidade;
    private JTextField campoValorUnitario;
    private JTextField campoValorTotal;
    private JTable tabelaVendas;
    private DefaultTableModel modeloTabela;

    public PainelVendas() {
        setLayout(new BorderLayout());
        setBackground(new Color(245, 247, 250));
        criarComponentes();
        listarVendas();
    }

    private void criarComponentes() {
        JLabel titulo = new JLabel("REGISTRO DE VENDAS");
        titulo.setFont(new Font("Arial", Font.BOLD, 22));
        titulo.setBorder(BorderFactory.createEmptyBorder(25, 30, 15, 0));

        JPanel painelFormulario = new JPanel(new GridBagLayout());
        painelFormulario.setBackground(Color.WHITE);
        painelFormulario.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(220, 220, 220)),
                BorderFactory.createEmptyBorder(20, 20, 20, 20)
        ));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        campoCodigo = new JTextField();
        campoCodigo.setEditable(false);

        campoCliente = new JTextField();
        campoProduto = new JTextField();
        campoQuantidade = new JTextField();
        campoValorUnitario = new JTextField();
        campoValorTotal = new JTextField();
        campoValorTotal.setEditable(false);

        adicionarCampo(painelFormulario, gbc, "Código da Venda", campoCodigo, 0, 0);
        adicionarCampo(painelFormulario, gbc, "Cliente ID", campoCliente, 0, 1);
        adicionarCampo(painelFormulario, gbc, "Produto ID", campoProduto, 0, 2);

        adicionarCampo(painelFormulario, gbc, "Quantidade", campoQuantidade, 1, 0);
        adicionarCampo(painelFormulario, gbc, "Valor Unitário", campoValorUnitario, 1, 1);
        adicionarCampo(painelFormulario, gbc, "Valor Total", campoValorTotal, 1, 2);

        JButton btnCalcular = criarBotao("Calcular Total", new Color(25, 118, 210));
        JButton btnFinalizar = criarBotao("Finalizar Venda", new Color(46, 125, 50));
        JButton btnLimpar = criarBotao("Limpar", new Color(90, 90, 90));

        JPanel painelBotoes = new JPanel(new FlowLayout(FlowLayout.LEFT));
        painelBotoes.setBackground(Color.WHITE);
        painelBotoes.add(btnCalcular);
        painelBotoes.add(btnFinalizar);
        painelBotoes.add(btnLimpar);

        gbc.gridx = 0;
        gbc.gridy = 6;
        gbc.gridwidth = 2;
        painelFormulario.add(painelBotoes, gbc);

        modeloTabela = new DefaultTableModel(
                new Object[]{"Código", "Cliente", "Produto", "Quantidade", "Valor Unitário", "Valor Total", "Data"}, 0
        );

        tabelaVendas = new JTable(modeloTabela);
        JScrollPane scroll = new JScrollPane(tabelaVendas);

        JPanel painelCentro = new JPanel(new BorderLayout(10, 10));
        painelCentro.setBackground(new Color(245, 247, 250));
        painelCentro.setBorder(BorderFactory.createEmptyBorder(0, 30, 30, 30));
        painelCentro.add(painelFormulario, BorderLayout.NORTH);
        painelCentro.add(scroll, BorderLayout.CENTER);

        add(titulo, BorderLayout.NORTH);
        add(painelCentro, BorderLayout.CENTER);

        btnCalcular.addActionListener(e -> calcularTotal());
        btnFinalizar.addActionListener(e -> finalizarVenda());
        btnLimpar.addActionListener(e -> limparCampos());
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

    private void calcularTotal() {
        try {
            int quantidade = Integer.parseInt(campoQuantidade.getText());
            double valorUnitario = Double.parseDouble(campoValorUnitario.getText().replace(",", "."));
            double total = quantidade * valorUnitario;

            campoValorTotal.setText(String.format("%.2f", total).replace(",", "."));

        } catch (NumberFormatException erro) {
            JOptionPane.showMessageDialog(this, "Informe quantidade e valor unitário válidos.");
        }
    }

    private void finalizarVenda() {
        if (campoCliente.getText().isEmpty()
                || campoProduto.getText().isEmpty()
                || campoQuantidade.getText().isEmpty()
                || campoValorUnitario.getText().isEmpty()
                || campoValorTotal.getText().isEmpty()) {

            JOptionPane.showMessageDialog(this, "Preencha os dados da venda e calcule o total.");
            return;
        }

        try {
            Venda venda = new Venda();

            venda.setClienteId(Integer.parseInt(campoCliente.getText()));
            venda.setProdutoId(Integer.parseInt(campoProduto.getText()));
            venda.setQuantidade(Integer.parseInt(campoQuantidade.getText()));
            venda.setValorUnitario(Double.parseDouble(campoValorUnitario.getText().replace(",", ".")));
            venda.setValorTotal(Double.parseDouble(campoValorTotal.getText().replace(",", ".")));

            VendaDAO dao = new VendaDAO();
            dao.cadastrarVenda(venda);

            limparCampos();
            listarVendas();

        } catch (NumberFormatException erro) {
            JOptionPane.showMessageDialog(this, "Cliente ID, Produto ID, quantidade e valores devem ser numéricos.");
        }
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

    private void limparCampos() {
        campoCodigo.setText("");
        campoCliente.setText("");
        campoProduto.setText("");
        campoQuantidade.setText("");
        campoValorUnitario.setText("");
        campoValorTotal.setText("");
    }
}