package br.edu.ufc.reservas.ui;

import br.edu.ufc.reservas.model.Sala;
import br.edu.ufc.reservas.service.SistemaReservasService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class ListaSalasGUI extends JFrame {

    public ListaSalasGUI(SistemaReservasService service) {

        setTitle("Salas do DETI");
        setSize(600, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        String[] colunas = {
                "ID",
                "Nome",
                "Tipo",
                "Capacidade"
        };

        DefaultTableModel model = new DefaultTableModel(colunas, 0);
        JTable tabela = new JTable(model);

        for (Sala s : service.listarSalas()) {
            model.addRow(new Object[]{
                    s.getId(),
                    s.getNome(),
                    s.getTipo(),
                    s.getCapacidade()
            });
        }

        add(new JScrollPane(tabela), BorderLayout.CENTER);
    }
}
