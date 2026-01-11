package br.edu.ufc.reservas.ui;

import br.edu.ufc.reservas.model.Reserva;
import br.edu.ufc.reservas.service.SistemaReservasService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.format.DateTimeFormatter;

public class ListarReservasGUI extends JFrame {

    public ListarReservasGUI(SistemaReservasService service) {

        setTitle("Reservas");
        setSize(700, 420);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

        String[] colunas = {"Sala", "Usuário", "Início", "Fim", "Finalidade"};
        DefaultTableModel model = new DefaultTableModel(colunas, 0);

        for (Reserva r : service.listarReservas()) {
            model.addRow(new Object[]{
                    r.getSala().getNome(),
                    r.getUsuario().getNome(),
                    r.getInicio().format(fmt),
                    r.getFim().format(fmt),
                    r.getFinalidade()
            });
        }

        JTable tabela = new JTable(model);

        JButton btnVoltar = new JButton("Voltar");
        btnVoltar.setFont(UIStyle.BUTTON_FONT);
        btnVoltar.addActionListener(e -> {
            new MainGUI().setVisible(true);
            dispose();
        });

        add(new JScrollPane(tabela), BorderLayout.CENTER);
        add(btnVoltar, BorderLayout.SOUTH);
    }
}
