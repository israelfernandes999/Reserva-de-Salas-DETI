package br.edu.ufc.reservas.ui;

import br.edu.ufc.reservas.model.Sala;
import br.edu.ufc.reservas.service.SistemaReservasService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class PesquisarDisponibilidadeGUI extends JFrame {

    private SistemaReservasService service;

    public PesquisarDisponibilidadeGUI(SistemaReservasService service) {
        this.service = service;

        setTitle("Disponibilidade de Salas");
        setSize(700, 450);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel root = new JPanel(new BorderLayout());
        root.setBackground(UIStyle.BACKGROUND);

        // ===== TITULO =====
        JLabel titulo = new JLabel("Pesquisar Disponibilidade", SwingConstants.CENTER);
        titulo.setFont(UIStyle.TITLE_FONT);
        titulo.setForeground(UIStyle.PRIMARY);
        titulo.setBorder(BorderFactory.createEmptyBorder(15, 10, 15, 10));

        // ===== FORMULARIO =====
        JPanel form = new JPanel(new GridLayout(2, 2, 10, 10));
        form.setBackground(UIStyle.BACKGROUND);
        form.setBorder(BorderFactory.createEmptyBorder(10, 40, 10, 40));

        JTextField txtInicio = new JTextField("10/01/2026 08:00");
        JTextField txtFim = new JTextField("10/01/2026 10:00");

        form.add(new JLabel("Início (dd/MM/yyyy HH:mm):"));
        form.add(txtInicio);
        form.add(new JLabel("Fim (dd/MM/yyyy HH:mm):"));
        form.add(txtFim);

        // ===== TABELA =====
        String[] colunas = {"ID", "Nome", "Tipo", "Capacidade"};
        DefaultTableModel model = new DefaultTableModel(colunas, 0);
        JTable tabela = new JTable(model);
        JScrollPane scroll = new JScrollPane(tabela);

        JPanel centro = new JPanel(new BorderLayout());
        centro.setBackground(UIStyle.BACKGROUND);
        centro.add(form, BorderLayout.NORTH);
        centro.add(scroll, BorderLayout.CENTER);

        // ===== BOTOES =====
        JPanel botoes = new JPanel();
        botoes.setBackground(UIStyle.BACKGROUND);

        JButton btnPesquisar = criarBotao("Pesquisar", UIStyle.SECONDARY);
        JButton btnVoltar = criarBotao("Voltar", UIStyle.PRIMARY);

        botoes.add(btnPesquisar);
        botoes.add(btnVoltar);

        // ===== AÇOES =====
        btnPesquisar.addActionListener(e -> {
            try {
                model.setRowCount(0);

                List<Sala> salas = service.buscarSalasDisponiveis(
                        txtInicio.getText().trim(),
                        txtFim.getText().trim()
                );

                for (Sala s : salas) {
                    model.addRow(new Object[]{
                            s.getId(),
                            s.getNome(),
                            s.getTipo(),
                            s.getCapacidade()
                    });
                }

                if (salas.isEmpty()) {
                    JOptionPane.showMessageDialog(this,
                            "Nenhuma sala disponível nesse horário.");
                }

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this,
                        "Formato inválido.\nUse: dd/MM/yyyy HH:mm",
                        "Erro",
                        JOptionPane.ERROR_MESSAGE);
            }
        });

        btnVoltar.addActionListener(e -> {
            new MainGUI().setVisible(true);
            dispose();
        });

        // ===== MONTAGEM FINAL =====
        root.add(titulo, BorderLayout.NORTH);
        root.add(centro, BorderLayout.CENTER);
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
