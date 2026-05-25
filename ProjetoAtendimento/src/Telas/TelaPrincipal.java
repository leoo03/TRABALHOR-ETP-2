package Telas;

import Modelo.Administrador;
import Modelo.Consultor;
import Modelo.Usuario;

import javax.swing.*;
import java.awt.*;

public class TelaPrincipal extends JFrame {

    private Usuario usuario;

    private JButton buttonCadastrarUsuario;
    private JButton buttonCadastrarPessoa;
    private JButton buttonFila;
    private JButton buttonAtender;

    public TelaPrincipal(Usuario usuario) {

        this.usuario = usuario;

        setTitle("Sistema de Atendimento");

        setSize(450, 300);

        setLocationRelativeTo(null);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setLayout(new FlowLayout());

        JLabel labelUsuario = new JLabel(
                "Usuario Logado: "
                        + usuario.getNomeUsuario()
                        + " - "
                        + usuario.getTipo()
        );

        add(labelUsuario);

        buttonCadastrarUsuario =
                new JButton("Cadastrar Usuario");

        buttonCadastrarPessoa =
                new JButton("Cadastrar Pessoa");

        buttonFila =
                new JButton("Visualizar Fila");

        buttonAtender =
                new JButton("Atender Pessoa");

        if (usuario instanceof Administrador) {

            add(buttonCadastrarUsuario);
            add(buttonCadastrarPessoa);
            add(buttonFila);
            add(buttonAtender);

        }

        if (usuario instanceof Consultor) {

            add(buttonFila);

        }

        buttonCadastrarUsuario.addActionListener(e -> {

            new TelaCadastroUsuario();

        });

        buttonCadastrarPessoa.addActionListener(e -> {

            new TelaCadastroPessoa();

        });

        buttonFila.addActionListener(e -> {

            new TelaFila();

        });

        buttonAtender.addActionListener(e -> {

            new TelaAtendimento();

        });

        setVisible(true);

    }

}//Fim da Classe