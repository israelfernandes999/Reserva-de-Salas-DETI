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
        setSize(520, 420);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel root = new JPanel(new BorderLayout());
        root.setBackground(UIStyle.BACKGROUND);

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

        JComboBox<String> cbFinalidades = new JComboBox<>();

        JTextField txtInicio = new JTextField("10/01/2026 08:00");
        JTextField txtFim = new JTextField("10/01/2026 10:00");

        form.add(new JLabel("Matrícula do Usuário:"));
        form.add(txtMatricula);

        form.add(new JLabel("Sala:"));
        form.add(cbSalas);

        form.add(new JLabel("Finalidade:"));
        form.add(cbFinalidades);

        form.add(new JLabel("Início (dd/MM/yyyy HH:mm):"));
        form.add(txtInicio);

        form.add(new JLabel("Fim (dd/MM/yyyy HH:mm):"));
        form.add(txtFim);

        // ===== BOTÕES =====
        JPanel botoes = new JPanel();
        botoes.setBackground(UIStyle.BACKGROUND);

        JButton btnSalvar = criarBotao("Salvar", UIStyle.SECONDARY);
        JButton btnVoltar = criarBotao("Voltar", UIStyle.PRIMARY);

        botoes.add(btnSalvar);
        botoes.add(btnVoltar);

        // ===== COMPORTAMENTO DINÂMICO =====
        cbSalas.addActionListener(e -> {
            Sala sala = (Sala) cbSalas.getSelectedItem();
            cbFinalidades.removeAllItems();

            if (sala != null) {
                for (String f : sala.getFinalidadesPermitidas()) {
                    cbFinalidades.addItem(f);
                }
            }
        });

        // Inicializa finalidades da primeira sala
        cbSalas.setSelectedIndex(0);

        // ===== AÇÕES =====
        btnSalvar.addActionListener(e -> {
            try {
                if (txtMatricula.getText().trim().isEmpty()) {
                    throw new IllegalArgumentException("Informe a matrícula.");
                }

                service.realizarReserva(
                        ((Sala) cbSalas.getSelectedItem()).getId(),
                        txtMatricula.getText().trim(),
                        txtInicio.getText().trim(),
                        txtFim.getText().trim(),
                        (String) cbFinalidades.getSelectedItem()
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

        root.add(titulo, BorderLayout.NORTH);
        root.add(form, BorderLayout.CENTER);
        root.add(botoes, BorderLayout.SOUTH);

        add(root);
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
