package br.edu.ufc.reservas.ui;

import br.edu.ufc.reservas.service.SistemaReservasService;

import javax.swing.*;
import java.awt.*;

public class MainGUI extends JFrame {

    private SistemaReservasService service;

    public MainGUI() {
        service = new SistemaReservasService();

        setTitle("Menu Principal");
        setSize(450, 420);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(UIStyle.BACKGROUND);

        JLabel titulo = new JLabel("Menu Principal", SwingConstants.CENTER);
        titulo.setFont(UIStyle.TITLE_FONT);
        titulo.setForeground(UIStyle.PRIMARY);
        titulo.setBorder(BorderFactory.createEmptyBorder(20, 10, 20, 10));

        JPanel botoes = new JPanel(new GridLayout(4, 1, 15, 15));
        botoes.setBackground(UIStyle.BACKGROUND);
        botoes.setBorder(BorderFactory.createEmptyBorder(10, 60, 20, 60));

        JButton btnUsuario = criarBotao("Cadastrar Usuário");
        JButton btnDisponibilidade = criarBotao("Pesquisar Disponibilidade");
        JButton btnReserva = criarBotao("Criar Reserva");
        JButton btnListar = criarBotao("Listar Reservas");

        botoes.add(btnUsuario);
        botoes.add(btnDisponibilidade);
        botoes.add(btnReserva);
        botoes.add(btnListar);

        panel.add(titulo, BorderLayout.NORTH);
        panel.add(botoes, BorderLayout.CENTER);

        add(panel);

        btnUsuario.addActionListener(e ->
                new CadastroUsuarioGUI(service).setVisible(true)
        );

        btnDisponibilidade.addActionListener(e ->
                new PesquisarDisponibilidadeGUI(service).setVisible(true)
        );

        btnReserva.addActionListener(e ->
                new CriarReservaGUI(service).setVisible(true)
        );

        btnListar.addActionListener(e ->
                new ListarReservasGUI(service).setVisible(true)
        );
    }

    private JButton criarBotao(String texto) {
        JButton btn = new JButton(texto);
        btn.setFont(UIStyle.BUTTON_FONT);
        btn.setBackground(UIStyle.SECONDARY);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setBorder(BorderFactory.createEmptyBorder(12, 20, 12, 20));
        return btn;
    }
}
