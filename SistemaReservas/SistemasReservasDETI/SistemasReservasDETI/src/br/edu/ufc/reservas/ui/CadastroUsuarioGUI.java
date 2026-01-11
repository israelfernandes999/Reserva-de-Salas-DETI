package br.edu.ufc.reservas.ui;

import br.edu.ufc.reservas.service.SistemaReservasService;

import javax.swing.*;
import java.awt.*;
import java.io.IOException;

public class CadastroUsuarioGUI extends JFrame {

    private SistemaReservasService service;

    public CadastroUsuarioGUI(SistemaReservasService service) {
        this.service = service;

        setTitle("Cadastro de Usuário");
        setSize(450, 320);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(UIStyle.BACKGROUND);

        JLabel titulo = new JLabel("Cadastro de Usuário", SwingConstants.CENTER);
        titulo.setFont(UIStyle.TITLE_FONT);
        titulo.setForeground(UIStyle.PRIMARY);
        titulo.setBorder(BorderFactory.createEmptyBorder(15, 10, 15, 10));

        JPanel form = new JPanel(new GridLayout(3, 2, 10, 10));
        form.setBackground(UIStyle.BACKGROUND);
        form.setBorder(BorderFactory.createEmptyBorder(10, 40, 10, 40));

        JTextField txtMatricula = new JTextField();
        JTextField txtNome = new JTextField();
        JTextField txtSetor = new JTextField();

        form.add(new JLabel("Matrícula:"));
        form.add(txtMatricula);
        form.add(new JLabel("Nome:"));
        form.add(txtNome);
        form.add(new JLabel("Setor:"));
        form.add(txtSetor);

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

        btnSalvar.addActionListener(e -> {
            try {
                service.cadastrarUsuario(
                        txtNome.getText().trim(),
                        txtMatricula.getText().trim(),
                        txtSetor.getText().trim()
                );
                JOptionPane.showMessageDialog(this, "Usuário cadastrado com sucesso!");
                dispose();
            } catch (IOException ex) {
                JOptionPane.showMessageDialog(this, "Erro ao salvar usuário.");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage());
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
