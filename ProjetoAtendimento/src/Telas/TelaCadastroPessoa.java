package Telas;

import Modelo.Pessoa;
import Util.DadosSistema;

import javax.swing.*;
import java.awt.*;

public class TelaCadastroPessoa extends JFrame {

    private JTextField txtId;
    private JTextField txtNome;
    private JTextField txtTelefone;
    private JTextField txtEmail;

    public TelaCadastroPessoa() {
        setTitle("Cadastro de Pessoa");
        setSize(380, 260);
        setLocationRelativeTo(null);
        setLayout(new FlowLayout());

        add(new JLabel("ID:"));
        txtId = new JTextField(20);
        add(txtId);

        add(new JLabel("Nome:"));
        txtNome = new JTextField(20);
        add(txtNome);

        add(new JLabel("Telefone:"));
        txtTelefone = new JTextField(20);
        add(txtTelefone);

        add(new JLabel("Email:"));
        txtEmail = new JTextField(20);
        add(txtEmail);

        JButton btnSalvar = new JButton("Salvar");
        add(btnSalvar);

        btnSalvar.addActionListener(e -> salvar());

        setVisible(true);
    }

    private void salvar() {
        try {
            int id = Integer.parseInt(txtId.getText());
            String nome = txtNome.getText();
            String telefone = txtTelefone.getText();
            String email = txtEmail.getText();

            DadosSistema.fila.enfileirar(new Pessoa(id, nome, telefone, email));
            JOptionPane.showMessageDialog(this, "Pessoa cadastrada");
            dispose();

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Dados invalidos");
        }
    }
}
