package sistemacontrolevendas;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;

public class PainelProdutos extends JPanel {

    private JTextField campoCodigo;
    private JTextField campoNome;
    private JTextField campoValor;
    private JTextField campoQuantidade;
    private JComboBox<String> campoStatus;
    private JTable tabelaProdutos;
    private DefaultTableModel modeloTabela;

    public PainelProdutos() {
        setLayout(new BorderLayout());
        setBackground(new Color(245, 247, 250));
        criarComponentes();
        listarProdutos();
    }

    private void criarComponentes() {
        JLabel titulo = new JLabel("CADASTRO DE PRODUTOS");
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

        campoNome = new JTextField();
        campoValor = new JTextField();
        campoQuantidade = new JTextField();
        campoStatus = new JComboBox<>(new String[]{"Ativo", "Inativo"});

        adicionarCampo(painelFormulario, gbc, "Código", campoCodigo, 0, 0);
        adicionarCampo(painelFormulario, gbc, "Nome do Produto", campoNome, 0, 1);
        adicionarCampo(painelFormulario, gbc, "Valor", campoValor, 0, 2);
        adicionarCampo(painelFormulario, gbc, "Quantidade", campoQuantidade, 1, 0);
        adicionarCampo(painelFormulario, gbc, "Status", campoStatus, 1, 1);

        JButton btnSalvar = criarBotao("Salvar", new Color(25, 118, 210));
        JButton btnLimpar = criarBotao("Limpar", new Color(90, 90, 90));

        JPanel painelBotoes = new JPanel(new FlowLayout(FlowLayout.LEFT));
        painelBotoes.setBackground(Color.WHITE);
        painelBotoes.add(btnSalvar);
        painelBotoes.add(btnLimpar);

        gbc.gridx = 0;
        gbc.gridy = 6;
        gbc.gridwidth = 2;
        painelFormulario.add(painelBotoes, gbc);

        modeloTabela = new DefaultTableModel(
                new Object[]{"Código", "Produto", "Valor", "Quantidade", "Status"}, 0
        );

        tabelaProdutos = new JTable(modeloTabela);
        JScrollPane scroll = new JScrollPane(tabelaProdutos);

        JPanel painelCentro = new JPanel(new BorderLayout(10, 10));
        painelCentro.setBackground(new Color(245, 247, 250));
        painelCentro.setBorder(BorderFactory.createEmptyBorder(0, 30, 30, 30));
        painelCentro.add(painelFormulario, BorderLayout.NORTH);
        painelCentro.add(scroll, BorderLayout.CENTER);

        add(titulo, BorderLayout.NORTH);
        add(painelCentro, BorderLayout.CENTER);

        btnSalvar.addActionListener(e -> salvarProduto());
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

    private void salvarProduto() {
        if (campoNome.getText().isEmpty()
                || campoValor.getText().isEmpty()
                || campoQuantidade.getText().isEmpty()) {

            JOptionPane.showMessageDialog(this, "Preencha nome, valor e quantidade.");
            return;
        }

        try {
            Produto produto = new Produto();

            produto.setNome(campoNome.getText());
            produto.setValor(Double.parseDouble(campoValor.getText().replace(",", ".")));
            produto.setQuantidade(Integer.parseInt(campoQuantidade.getText()));
            produto.setStatus(campoStatus.getSelectedItem().toString());

            ProdutoDAO dao = new ProdutoDAO();
            dao.cadastrarProduto(produto);

            limparCampos();
            listarProdutos();

        } catch (NumberFormatException erro) {
            JOptionPane.showMessageDialog(this, "Informe valor e quantidade válidos.");
        }
    }

    private void listarProdutos() {
        modeloTabela.setRowCount(0);

        ProdutoDAO dao = new ProdutoDAO();
        ArrayList<Produto> lista = dao.listarProdutos();

        for (Produto produto : lista) {
            modeloTabela.addRow(new Object[]{
                    produto.getId(),
                    produto.getNome(),
                    produto.getValor(),
                    produto.getQuantidade(),
                    produto.getStatus()
            });
        }
    }

    private void limparCampos() {
        campoCodigo.setText("");
        campoNome.setText("");
        campoValor.setText("");
        campoQuantidade.setText("");
        campoStatus.setSelectedIndex(0);
    }
}