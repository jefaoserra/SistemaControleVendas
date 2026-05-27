package sistemacontrolevendas;

import javax.swing.*;
import java.awt.*;

public class TelaLogin extends JFrame {

    private JTextField campoLogin;
    private JPasswordField campoSenha;
    private JButton botaoEntrar;

    public TelaLogin() {
        configurarJanela();
        criarComponentes();
    }

    private void configurarJanela() {
        setTitle("SistemaControleVendas - Login");
        setSize(500, 380);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
    }

    private void criarComponentes() {
        JPanel painelFundo = new JPanel(new GridBagLayout());
        painelFundo.setBackground(new Color(245, 247, 250));

        JPanel card = new JPanel(new GridBagLayout());
        card.setPreferredSize(new Dimension(360, 270));
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createLineBorder(new Color(220, 220, 220)));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(7, 20, 7, 20);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel titulo = new JLabel("SistemaControleVendas");
        titulo.setFont(new Font("Arial", Font.BOLD, 22));
        titulo.setForeground(new Color(25, 118, 210));
        titulo.setHorizontalAlignment(SwingConstants.CENTER);

        JLabel subtitulo = new JLabel("Controle de produtos, clientes e vendas");
        subtitulo.setFont(new Font("Arial", Font.PLAIN, 12));
        subtitulo.setForeground(new Color(90, 90, 90));
        subtitulo.setHorizontalAlignment(SwingConstants.CENTER);

        JLabel labelLogin = new JLabel("Login");
        campoLogin = new JTextField();

        JLabel labelSenha = new JLabel("Senha");
        campoSenha = new JPasswordField();

        botaoEntrar = new JButton("Entrar");
        botaoEntrar.setBackground(new Color(25, 118, 210));
        botaoEntrar.setForeground(Color.WHITE);
        botaoEntrar.setFocusPainted(false);

        JLabel aviso = new JLabel("Acesso restrito aos usuários do sistema");
        aviso.setFont(new Font("Arial", Font.PLAIN, 11));
        aviso.setForeground(new Color(100, 100, 100));
        aviso.setHorizontalAlignment(SwingConstants.CENTER);

        gbc.gridx = 0;
        gbc.gridy = 0;
        card.add(titulo, gbc);

        gbc.gridy = 1;
        card.add(subtitulo, gbc);

        gbc.gridy = 2;
        card.add(labelLogin, gbc);

        gbc.gridy = 3;
        card.add(campoLogin, gbc);

        gbc.gridy = 4;
        card.add(labelSenha, gbc);

        gbc.gridy = 5;
        card.add(campoSenha, gbc);

        gbc.gridy = 6;
        card.add(botaoEntrar, gbc);

        gbc.gridy = 7;
        card.add(aviso, gbc);

        painelFundo.add(card);
        add(painelFundo);

        botaoEntrar.addActionListener(e -> entrarNoSistema());
    }

    private void entrarNoSistema() {
        String login = campoLogin.getText();
        String senha = new String(campoSenha.getPassword());

        if (login.isEmpty() || senha.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Preencha login e senha.");
            return;
        }

        TelaPrincipal telaPrincipal = new TelaPrincipal();
        telaPrincipal.setVisible(true);
        dispose();
    }
}