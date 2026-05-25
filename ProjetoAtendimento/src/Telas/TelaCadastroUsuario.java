package Telas;

import Modelo.Administrador;
import Modelo.Consultor;
import Util.DadosSistema;

import javax.swing.*;
import java.awt.*;

public class TelaCadastroUsuario extends JFrame {

    private JLabel labelId;
    private JLabel labelUsuario;
    private JLabel labelSenha;
    private JLabel labelTipo;

    private JTextField textId;
    private JTextField textUsuario;
    private JTextField textSenha;

    private JComboBox comboTipo;

    private JButton buttonCadastrar;

    public TelaCadastroUsuario(){

        setTitle("Cadastro de Usuario");

        setSize(350,300);

        setLocationRelativeTo(null);

        setLayout(new FlowLayout());

        labelId = new JLabel("ID:");
        textId = new JTextField(20);

        labelUsuario = new JLabel("Usuario:");
        textUsuario = new JTextField(20);

        labelSenha = new JLabel("Senha:");
        textSenha = new JTextField(20);

        labelTipo = new JLabel("Tipo:");

        comboTipo = new JComboBox();

        comboTipo.addItem("Administrador");
        comboTipo.addItem("Consultor");

        buttonCadastrar =
                new JButton("Cadastrar");

        add(labelId);
        add(textId);

        add(labelUsuario);
        add(textUsuario);

        add(labelSenha);
        add(textSenha);

        add(labelTipo);
        add(comboTipo);

        add(buttonCadastrar);

        buttonCadastrar.addActionListener(e -> {

            cadastrarUsuario();

        });

        setVisible(true);

    }

    public void cadastrarUsuario(){

        int id =
                Integer.parseInt(textId.getText());

        String usuario =
                textUsuario.getText();

        String senha =
                textSenha.getText();

        String tipo =
                comboTipo.getSelectedItem().toString();

        if(tipo.equals("Administrador")){

            Administrador administrador =
                    new Administrador(id,
                            usuario,
                            senha);

            DadosSistema.usuarios
                    .inserir(administrador);

        }

        if(tipo.equals("Consultor")){

            Consultor consultor =
                    new Consultor(id,
                            usuario,
                            senha);

            DadosSistema.usuarios
                    .inserir(consultor);

        }

        JOptionPane.showMessageDialog(null,
                "Usuario cadastrado");

    }

}//Fim da Classe