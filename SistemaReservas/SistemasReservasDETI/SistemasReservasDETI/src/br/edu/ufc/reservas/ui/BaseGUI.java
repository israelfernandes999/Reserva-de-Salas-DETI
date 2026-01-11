package br.edu.ufc.reservas.ui;

import javax.swing.*;

public abstract class BaseGUI extends JFrame {

    protected void voltar() {
        new MainGUI().setVisible(true);
        dispose();
    }

    protected JButton criarBotaoVoltar() {
        JButton btnVoltar = new JButton("Voltar");
        btnVoltar.setFont(UIStyle.BUTTON_FONT);
        btnVoltar.addActionListener(e -> voltar());
        return btnVoltar;
    }
}
