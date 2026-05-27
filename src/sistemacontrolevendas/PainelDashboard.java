package sistemacontrolevendas;

import javax.swing.*;
import java.awt.*;

public class PainelDashboard extends JPanel {

    public PainelDashboard() {
        setLayout(new BorderLayout());
        setBackground(new Color(245, 247, 250));
        criarComponentes();
    }

    private void criarComponentes() {
        JLabel titulo = new JLabel("BEM-VINDO AO SISTEMA");
        titulo.setFont(new Font("Arial", Font.BOLD, 26));
        titulo.setHorizontalAlignment(SwingConstants.CENTER);
        titulo.setBorder(BorderFactory.createEmptyBorder(40, 0, 30, 0));

        JPanel painelCards = new JPanel(new GridLayout(1, 4, 20, 20));
        painelCards.setBackground(new Color(245, 247, 250));
        painelCards.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));

        painelCards.add(criarCard("Total de Produtos", "120"));
        painelCards.add(criarCard("Total de Clientes", "85"));
        painelCards.add(criarCard("Vendas Realizadas", "45"));
        painelCards.add(criarCard("Valor Total Vendido", "R$ 12.450,00"));

        add(titulo, BorderLayout.NORTH);
        add(painelCards, BorderLayout.CENTER);
    }

    private JPanel criarCard(String titulo, String valor) {
        JPanel card = new JPanel(new BorderLayout());
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createLineBorder(new Color(220, 220, 220)));

        JLabel labelTitulo = new JLabel(titulo);
        labelTitulo.setHorizontalAlignment(SwingConstants.CENTER);
        labelTitulo.setFont(new Font("Arial", Font.BOLD, 13));
        labelTitulo.setBorder(BorderFactory.createEmptyBorder(20, 5, 10, 5));

        JLabel labelValor = new JLabel(valor);
        labelValor.setHorizontalAlignment(SwingConstants.CENTER);
        labelValor.setFont(new Font("Arial", Font.BOLD, 28));
        labelValor.setForeground(new Color(25, 118, 210));

        card.add(labelTitulo, BorderLayout.NORTH);
        card.add(labelValor, BorderLayout.CENTER);

        return card;
    }
}