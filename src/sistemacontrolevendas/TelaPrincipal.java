package sistemacontrolevendas;

import javax.swing.*;
import java.awt.*;

public class TelaPrincipal extends JFrame {

    private JPanel painelConteudo;

    public TelaPrincipal() {
        configurarJanela();
        criarLayout();
        mostrarPainel(new PainelDashboard());
    }

    private void configurarJanela() {
        setTitle("SistemaControleVendas");
        setSize(1100, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(true);
    }

    private void criarLayout() {
        setLayout(new BorderLayout());

        JPanel painelTopo = new JPanel(new BorderLayout());
        painelTopo.setBackground(Color.WHITE);
        painelTopo.setPreferredSize(new Dimension(1100, 55));
        painelTopo.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, new Color(220, 220, 220)));

        JLabel titulo = new JLabel("  SistemaControleVendas");
        titulo.setFont(new Font("Arial", Font.BOLD, 18));
        titulo.setForeground(new Color(25, 118, 210));

        JLabel usuario = new JLabel("Usuário: Administrador  ");
        usuario.setFont(new Font("Arial", Font.PLAIN, 13));

        painelTopo.add(titulo, BorderLayout.WEST);
        painelTopo.add(usuario, BorderLayout.EAST);

        JPanel menuLateral = new JPanel();
        menuLateral.setBackground(new Color(250, 250, 250));
        menuLateral.setPreferredSize(new Dimension(190, 700));
        menuLateral.setLayout(new GridLayout(8, 1, 0, 8));
        menuLateral.setBorder(BorderFactory.createEmptyBorder(20, 10, 20, 10));

        JButton btnDashboard = criarBotaoMenu("Dashboard");
        JButton btnProdutos = criarBotaoMenu("Produtos");
        JButton btnClientes = criarBotaoMenu("Clientes");
        JButton btnVendas = criarBotaoMenu("Vendas");
        JButton btnConsultas = criarBotaoMenu("Consultas");
        JButton btnSair = criarBotaoMenu("Sair");

        menuLateral.add(btnDashboard);
        menuLateral.add(btnProdutos);
        menuLateral.add(btnClientes);
        menuLateral.add(btnVendas);
        menuLateral.add(btnConsultas);
        menuLateral.add(new JLabel(""));
        menuLateral.add(new JLabel(""));
        menuLateral.add(btnSair);

        painelConteudo = new JPanel(new BorderLayout());
        painelConteudo.setBackground(new Color(245, 247, 250));

        add(painelTopo, BorderLayout.NORTH);
        add(menuLateral, BorderLayout.WEST);
        add(painelConteudo, BorderLayout.CENTER);

        btnDashboard.addActionListener(e -> mostrarPainel(new PainelDashboard()));
        btnProdutos.addActionListener(e -> mostrarPainel(new PainelProdutos()));
        btnClientes.addActionListener(e -> mostrarPainel(new PainelClientes()));
        btnVendas.addActionListener(e -> mostrarPainel(new PainelVendas()));
        btnConsultas.addActionListener(e -> mostrarPainel(new PainelConsultaVendas()));
        btnSair.addActionListener(e -> sair());
    }

    private JButton criarBotaoMenu(String texto) {
        JButton botao = new JButton(texto);
        botao.setFocusPainted(false);
        botao.setHorizontalAlignment(SwingConstants.LEFT);
        botao.setBackground(Color.WHITE);
        botao.setForeground(new Color(40, 40, 40));
        botao.setFont(new Font("Arial", Font.PLAIN, 14));
        return botao;
    }

    private void mostrarPainel(JPanel painel) {
        painelConteudo.removeAll();
        painelConteudo.add(painel, BorderLayout.CENTER);
        painelConteudo.revalidate();
        painelConteudo.repaint();
    }

    private void sair() {
        int opcao = JOptionPane.showConfirmDialog(
                this,
                "Deseja sair do sistema?",
                "Confirmação",
                JOptionPane.YES_NO_OPTION
        );

        if (opcao == JOptionPane.YES_OPTION) {
            TelaLogin login = new TelaLogin();
            login.setVisible(true);
            dispose();
        }
    }
}