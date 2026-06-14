package App2;

import javax.swing.*;
import java.awt.*;

import ClassService.*;
import MessageService.*;
import TestService.*;
import UserService.*;

public class Dashboard extends JFrame {
    private AppVirtual app;
    private JLabel nomeUsuario;
    private JLabel tipoUsuario;
    private JButton plusButton;
    private Cadastro cadastro;
    private JPanel classesPanel;

    public Dashboard(AppVirtual virtual) {
        this.app=virtual;
        //Construtor de Classe
        nomeUsuario = new JLabel("Nenhum usuário");//==null
        tipoUsuario = new JLabel("Desconectado");//==null
        //usuarioService = new UsuarioService();
        cadastro = new Cadastro(app.usuarios());
        plusButton = new JButton("+");
        app.idUser=1L;
        app.idRoom=1L;
        app.idMsg=1L;

        // Configurações da janela
        setTitle("Sistema Acadêmico");
        setSize(1000, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Layout principal
        setLayout(new BorderLayout());

        // PAINEL SUPERIOR (HEADER)
        //---------------------------------
        JPanel headerPanel = new JPanel();
        headerPanel.setBackground(Color.red);
        //
        JLabel titulo = new JLabel("Sistema Acadêmico");
        titulo.setFont(new Font("Arial", Font.BOLD, 48));
        titulo.setForeground(Color.white);
        headerPanel.add(titulo);
        add(headerPanel, BorderLayout.NORTH);

        // PAINEL DO USUÁRIO (ESQUERDA)
        //---------------------------------
        JPanel userPanel = new JPanel();
        userPanel.setPreferredSize(new Dimension(220, 0));
        userPanel.setBackground(new Color(00, 00, 200));
        //JPanel do Usuário, nome e tipo
        userPanel.setLayout(new BoxLayout(userPanel, BoxLayout.Y_AXIS));
        userPanel.add(Box.createVerticalStrut(20));

        JLabel avatar = new JLabel("👤");
        avatar.setFont(new Font("Arial", Font.PLAIN, 100));
        avatar.setAlignmentX(Component.CENTER_ALIGNMENT);
        userPanel.add(avatar);
        userPanel.add(Box.createVerticalStrut(15));

        nomeUsuario = new JLabel("Nenhum usuário");
        nomeUsuario.setAlignmentX(Component.CENTER_ALIGNMENT);
        nomeUsuario.setFont(new Font("Times New Roman",Font.BOLD,24));
        nomeUsuario.setForeground(Color.white);
        userPanel.add(nomeUsuario);

        tipoUsuario = new JLabel("Desconectado");
        tipoUsuario.setAlignmentX(Component.CENTER_ALIGNMENT);
        tipoUsuario.setFont(new Font("Times New Roman",Font.BOLD,18));
        tipoUsuario.setForeground(Color.white);
        userPanel.add(tipoUsuario);
        userPanel.add(Box.createVerticalStrut(30));

        //JPanel para os botões de Cadastro

        JButton loginButton = new JButton("Login");
        loginButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        userPanel.add(loginButton);
        userPanel.add(Box.createVerticalStrut(10));
        loginButton.addActionListener(e->{
            String email =
                    JOptionPane.showInputDialog(this, "Email:");
            if(email == null)
                return;
            String senha = JOptionPane.showInputDialog(this, "Senha:");
            if(senha == null)
                return;
            Usuario usuario = cadastro.login(email, senha);
            if(usuario != null){
                app.setUsuarioLogado(usuario);
                atualizarUsuario();
                JOptionPane.showMessageDialog(this, "Login realizado!");

            }else{
                JOptionPane.showMessageDialog(this, "Usuário não encontrado!");

            }
        });

        JButton signinButton = new JButton("Cadastrar");
        signinButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        userPanel.add(signinButton);
        userPanel.add(Box.createVerticalStrut(10));
        signinButton.addActionListener(e->{
            CadastroDialog dialog = new CadastroDialog(this);
            dialog.setVisible(true);
            if(!dialog.foiConfirmado()) return;

            Usuario usuario =
                    cadastro.cadastrar(
                            app.idUser++, dialog.getNome(), dialog.getEmail(), dialog.getSenha(), dialog.getTipo());

            if(usuario != null){
                JOptionPane.showMessageDialog(this, "Usuário cadastrado!");
            }
        });

        JButton logoutButton = new JButton("Logout");
        logoutButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        logoutButton.addActionListener(e -> {
            app.setUsuarioLogado(null);
            atualizarUsuario();
            JOptionPane.showMessageDialog(this,"Logout realizado!!");
        });
        userPanel.add(logoutButton);

        add(userPanel, BorderLayout.WEST);

        // PAINEL CENTRAL (TURMAS)
        //---------------------------------

        classesPanel = new JPanel();
        //A ideia do Layout é que ele possa se adaptar Horizontalmente, e scrollar Verticalmente
        classesPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 20, 20));

        //Botão para criar uma nova turma dentro do Painel
        plusButton.addActionListener(e->{
            if(!app.estaLogado()){
                JOptionPane.showMessageDialog(this, "Faça login primeiro!");
                return;
            }

            String nome =
                    JOptionPane.showInputDialog(this, "Nome da Sala:");
            if(nome == null)
                return;
            String descricao = JOptionPane.showInputDialog(this, "Descricao da Turma:");
            if(descricao == null)
                return;
            Turma classe=app.turmas().criarTurma(app.idRoom++,nome,descricao);
            classesPanel.add(createClassCard(classe));
            classesPanel.revalidate();
            classesPanel.repaint();
        });
        classesPanel.add(plusButton);
        // SCROLL
        JScrollPane scrollPane = new JScrollPane(classesPanel);
        add(scrollPane);
        carregarTurmas();
        atualizarUsuario();
        setVisible(true);
    }

    //---------------------------------
    // MÉTODO AUXILIAR
    //---------------------------------

    private JPanel createClassCard(Turma turma) {

        JPanel card = new JPanel();
        card.setPreferredSize(new Dimension(180, 120));
        card.setBorder(
                BorderFactory.createEtchedBorder()
        );

        card.setLayout(new BorderLayout());
        JLabel nome = new JLabel(turma.getNome(), SwingConstants.CENTER);
        JButton abrir = new JButton("Abrir");
        abrir.addActionListener(e -> {
            Sala tela = new Sala(app, turma);
            tela.setVisible(true);
        });
        card.add(nome, BorderLayout.CENTER);
        card.add(abrir, BorderLayout.SOUTH);
        return card;
    }

    public void atualizarUsuario() {
        if(app.estaLogado()){
            Usuario usuario = app.getUsuarioLogado();
            nomeUsuario.setText(usuario.getNome());
            tipoUsuario.setText(usuario.getTipo());
        }
        else{
            nomeUsuario.setText("Nenhum usuário");
            tipoUsuario.setText("Desconectado");
        }
    }

    public void carregarTurmas() {
        classesPanel.removeAll();
        for(Turma turma :
                app.turmas()
                        .listarTurmas()) {
            classesPanel.add(createClassCard(turma));

        }
        classesPanel.add(plusButton);
        classesPanel.revalidate();
        classesPanel.repaint();
    }

}