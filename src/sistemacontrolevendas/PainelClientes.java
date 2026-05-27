package sistemacontrolevendas;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;

public class PainelClientes extends JPanel {

    private JTextField campoCodigo;
    private JTextField campoNome;
    private JTextField campoTelefone;
    private JTextField campoEmail;
    private JTable tabelaClientes;
    private DefaultTableModel modeloTabela;

    public PainelClientes() {
        setLayout(new BorderLayout());
        setBackground(new Color(245, 247, 250));
        criarComponentes();
        listarClientes();
    }

    private void criarComponentes() {
        JLabel titulo = new JLabel("CADASTRO DE CLIENTES");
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
        campoTelefone = new JTextField();
        campoEmail = new JTextField();

        adicionarCampo(painelFormulario, gbc, "Código", campoCodigo, 0, 0);
        adicionarCampo(painelFormulario, gbc, "Nome", campoNome, 0, 1);
        adicionarCampo(painelFormulario, gbc, "Telefone", campoTelefone, 1, 0);
        adicionarCampo(painelFormulario, gbc, "E-mail", campoEmail, 1, 1);

        JButton btnSalvar = criarBotao("Salvar", new Color(25, 118, 210));
        JButton btnLimpar = criarBotao("Limpar", new Color(90, 90, 90));

        JPanel painelBotoes = new JPanel(new FlowLayout(FlowLayout.LEFT));
        painelBotoes.setBackground(Color.WHITE);
        painelBotoes.add(btnSalvar);
        painelBotoes.add(btnLimpar);

        gbc.gridx = 0;
        gbc.gridy = 4;
        gbc.gridwidth = 2;
        painelFormulario.add(painelBotoes, gbc);

        modeloTabela = new DefaultTableModel(
                new Object[]{"Código", "Nome", "Telefone", "E-mail"}, 0
        );

        tabelaClientes = new JTable(modeloTabela);
        JScrollPane scroll = new JScrollPane(tabelaClientes);

        JPanel painelCentro = new JPanel(new BorderLayout(10, 10));
        painelCentro.setBackground(new Color(245, 247, 250));
        painelCentro.setBorder(BorderFactory.createEmptyBorder(0, 30, 30, 30));
        painelCentro.add(painelFormulario, BorderLayout.NORTH);
        painelCentro.add(scroll, BorderLayout.CENTER);

        add(titulo, BorderLayout.NORTH);
        add(painelCentro, BorderLayout.CENTER);

        btnSalvar.addActionListener(e -> salvarCliente());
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

    private void salvarCliente() {
        if (campoNome.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Preencha o nome do cliente.");
            return;
        }

        Cliente cliente = new Cliente();
        cliente.setNome(campoNome.getText());
        cliente.setTelefone(campoTelefone.getText());
        cliente.setEmail(campoEmail.getText());

        ClienteDAO dao = new ClienteDAO();
        dao.cadastrarCliente(cliente);

        limparCampos();
        listarClientes();
    }

    private void listarClientes() {
        modeloTabela.setRowCount(0);

        ClienteDAO dao = new ClienteDAO();
        ArrayList<Cliente> lista = dao.listarClientes();

        for (Cliente cliente : lista) {
            modeloTabela.addRow(new Object[]{
                    cliente.getId(),
                    cliente.getNome(),
                    cliente.getTelefone(),
                    cliente.getEmail()
            });
        }
    }

    private void limparCampos() {
        campoCodigo.setText("");
        campoNome.setText("");
        campoTelefone.setText("");
        campoEmail.setText("");
    }
}