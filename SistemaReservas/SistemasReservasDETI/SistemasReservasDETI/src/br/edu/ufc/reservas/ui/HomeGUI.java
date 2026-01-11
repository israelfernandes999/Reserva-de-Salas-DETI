package br.edu.ufc.reservas.ui;

import javax.swing.*;
import java.awt.*;

public class HomeGUI extends JFrame {

    public HomeGUI() {
        setTitle("Sistema de Reservas - DETI");
        setSize(500, 350);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(UIStyle.BACKGROUND);

        JLabel titulo = new JLabel(
                "<html><center>Sistema de Reserva de Salas<br/>DETI</center></html>",
                SwingConstants.CENTER
        );
        titulo.setFont(UIStyle.TITLE_FONT);
        titulo.setForeground(UIStyle.PRIMARY);
        titulo.setBorder(BorderFactory.createEmptyBorder(40, 10, 20, 10));

        JButton btnEntrar = new JButton("Entrar no Sistema");
        estilizarBotao(btnEntrar, UIStyle.PRIMARY);

        JPanel centro = new JPanel();
        centro.setBackground(UIStyle.BACKGROUND);
        centro.add(btnEntrar);

        panel.add(titulo, BorderLayout.NORTH);
        panel.add(centro, BorderLayout.CENTER);

        add(panel);

        btnEntrar.addActionListener(e -> {
            new MainGUI().setVisible(true);
            dispose();
        });
    }

    private void estilizarBotao(JButton btn, Color cor) {
        btn.setFont(UIStyle.BUTTON_FONT);
        btn.setBackground(cor);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setBorder(BorderFactory.createEmptyBorder(10, 25, 10, 25));
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new HomeGUI().setVisible(true));
    }
}
