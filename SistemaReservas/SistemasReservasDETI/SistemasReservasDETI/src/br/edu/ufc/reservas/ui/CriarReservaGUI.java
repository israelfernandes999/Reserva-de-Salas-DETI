package br.edu.ufc.reservas.ui;

import br.edu.ufc.reservas.model.Sala;
import br.edu.ufc.reservas.service.SistemaReservasService;

import javax.swing.*;
import java.awt.*;

public class CriarReservaGUI extends JFrame {

    private SistemaReservasService service;

    public CriarReservaGUI(SistemaReservasService service) {
        this.service = service;

        setTitle("Criar Reserva");
        setSize(500, 420);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(UIStyle.BACKGROUND);

        // ===== TÍTULO =====
        JLabel titulo = new JLabel("Criar Reserva", SwingConstants.CENTER);
        titulo.setFont(UIStyle.TITLE_FONT);
        titulo.setForeground(UIStyle.PRIMARY);
        titulo.setBorder(BorderFactory.createEmptyBorder(15, 10, 15, 10));

        // ===== FORMULÁRIO =====
        JPanel form = new JPanel(new GridLayout(5, 2, 10, 10));
        form.setBackground(UIStyle.BACKGROUND);
        form.setBorder(BorderFactory.createEmptyBorder(10, 40, 10, 40));

        JTextField txtMatricula = new JTextField();
        JComboBox<Sala> cbSalas =
                new JComboBox<>(service.listarSalas().toArray(new Sala[0]));

        JTextField txtInicio = new JTextField("10/01/2026 08:00");
        JTextField txtFim = new JTextField("10/01/2026 10:00");
        JTextField txtFinalidade = new JTextField();

        form.add(new JLabel("Matrícula do Usuário:"));
        form.add(txtMatricula);

        form.add(new JLabel("Sala:"));
        form.add(cbSalas);

        form.add(new JLabel("Início (dd/MM/yyyy HH:mm):"));
        form.add(txtInicio);

        form.add(new JLabel("Fim (dd/MM/yyyy HH:mm):"));
        form.add(txtFim);

        form.add(new JLabel("Finalidade:"));
        form.add(txtFinalidade);

        // ===== BOTOES =====
        JPanel botoes = new JPanel();
        botoes.setBackground(UIStyle.BACKGROUND);

        JButton btnSalvar = criarBotao("Salvar", UIStyle.SECONDARY);
        JButton btnVoltar = criarBotao("Voltar", UIStyle.PRIMARY);

        botoes.add(btnSalvar);
        botoes.add(btnVoltar);

        panel.add(titulo, BorderLayout.NORTH);
        panel.add(form, BorderLayout.CENTER);
        panel.add(botoes, BorderLayout.SOUTH);

        add(panel);

        // ===== AÇOES =====
        btnSalvar.addActionListener(e -> {
            try {
                if (txtMatricula.getText().trim().isEmpty()
                        || txtFinalidade.getText().trim().isEmpty()) {
                    throw new IllegalArgumentException("Todos os campos são obrigatórios.");
                }

                service.realizarReserva(
                        ((Sala) cbSalas.getSelectedItem()).getId(),
                        txtMatricula.getText().trim(),
                        txtInicio.getText().trim(),
                        txtFim.getText().trim(),
                        txtFinalidade.getText().trim()
                );

                JOptionPane.showMessageDialog(this,
                        "Reserva criada com sucesso!");

                dispose();

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this,
                        ex.getMessage(),
                        "Erro",
                        JOptionPane.ERROR_MESSAGE);
            }
        });

        btnVoltar.addActionListener(e -> {
            new MainGUI().setVisible(true);
            dispose();
        });
    }

    private JButton criarBotao(String texto, Color cor) {
        JButton btn = new JButton(texto);
        btn.setFont(UIStyle.BUTTON_FONT);
        btn.setBackground(cor);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setBorder(BorderFactory.createEmptyBorder(8, 20, 8, 20));
        return btn;
    }
}
