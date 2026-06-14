package App2;

import ClassService.*;
import MessageService.*;
import TestService.*;
import UserService.*;

import javax.swing.*;
import java.awt.*;
import java.time.LocalDate;

public class Sala extends JFrame {

    private AppVirtual app;

    private Turma turma;

    private JPanel conteudoPanel;

    public Sala(AppVirtual app, Turma turma){
        //Construtor de Classe
        this.app = app;
        this.turma = turma;

        //Montando a janela
        setTitle("Sala - " + turma.getNome());
        setSize(900, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());

        //Título
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(new Color(150, 00, 00));
        JLabel titulo = new JLabel(turma.getNome());
        titulo.setFont(new Font("Times New Roman", Font.BOLD, 48));
        titulo.setForeground(Color.white);
        JLabel usuario = new JLabel(app.getUsuarioLogado().getNome());
        usuario.setFont(new Font("Arial", Font.BOLD, 48));
        usuario.setForeground(Color.yellow);
        header.add(titulo, BorderLayout.WEST);
        header.add(usuario, BorderLayout.EAST);

        add(header, BorderLayout.NORTH);
        //Menu Lateral
        JPanel menu = new JPanel();
        menu.setLayout(new BoxLayout(menu,BoxLayout.Y_AXIS));
        menu.setPreferredSize(new Dimension(140, 0));
        menu.setBackground(new Color(00, 160, 00));

        JButton mensagensBtn = new JButton("Mensagens");
        mensagensBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
        JButton membrosBtn = new JButton("Membros");
        membrosBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
        JButton notasBtn = new JButton("Notas");
        notasBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
        JButton voltarBtn = new JButton("Voltar");
        voltarBtn.setAlignmentX(Component.CENTER_ALIGNMENT);

        menu.add(mensagensBtn);
        menu.add(membrosBtn);
        menu.add(notasBtn);
        menu.add(voltarBtn);

        add(menu, BorderLayout.WEST);
        //Painel Dinâmico
        conteudoPanel = new JPanel();
        conteudoPanel.setLayout(
                new BoxLayout(conteudoPanel, BoxLayout.Y_AXIS));

        add(new JScrollPane(conteudoPanel),BorderLayout.CENTER);

        //Alguns Métodos
        membrosBtn.addActionListener(e -> {

            conteudoPanel.removeAll();
            mostrarMembros();
            conteudoPanel.revalidate();
            conteudoPanel.repaint();
        });
        notasBtn.addActionListener(e->{
            conteudoPanel.removeAll();
            mostrarNotas();
            conteudoPanel.revalidate();
            conteudoPanel.repaint();
        });
        mensagensBtn.addActionListener(e -> {
            conteudoPanel.removeAll();
            mostrarMensagens();
            conteudoPanel.revalidate();
            conteudoPanel.repaint();

        });
        voltarBtn.addActionListener(e -> dispose());

    }
    private void mostrarMensagens(){
        conteudoPanel.removeAll();
        JButton novaMensagem = new JButton("Nova Mensagem");
        novaMensagem.addActionListener(e -> criarMensagem());
        conteudoPanel.add(novaMensagem);
        for(Mensagem mensagem : app.mensagens().listarMensagensTurma(turma.getId())){
            conteudoPanel.add(criarCardMensagem(mensagem));
        }
        conteudoPanel.revalidate();
        conteudoPanel.repaint();
    }

    private JPanel criarCardMensagem(
            Mensagem mensagem){

        JPanel card =
                new JPanel();

        card.setLayout(
                new BoxLayout(
                        card,
                        BoxLayout.Y_AXIS));
        card.setBorder(BorderFactory.createEtchedBorder());
        card.setBackground(Color.yellow);
        JLabel titulo = new JLabel(mensagem.getTitulo());
        JLabel descricao = new JLabel(mensagem.getConteudo());
        JLabel detalhe = new JLabel();

        if(mensagem instanceof Material){

            Material material = (Material) mensagem;

            detalhe.setText("Arquivo: " + material.getArquivo());

        }

        else if(mensagem instanceof Atividade){

            Atividade atividade = (Atividade) mensagem;

            detalhe.setText("Prazo: " + atividade.getPrazo());

        }

        card.add(titulo);
        card.add(descricao);
        card.add(detalhe);

        return card;
    }
    private void criarMensagem(){
        String[] opcoes = {"Material", "Atividade"};
        String escolha =
                (String) JOptionPane.showInputDialog(
                        this,
                        "Tipo de mensagem:",
                        "Nova Mensagem",
                        JOptionPane.QUESTION_MESSAGE,
                        null, opcoes, opcoes[0]);

        if(escolha == null) return;
        if(escolha.equals("Material")){
            criarMaterial();
        }
        if(escolha.equals("Atividade")){
            criarAtividade();
        }
    }

    private void criarMaterial(){

        String titulo =
                JOptionPane.showInputDialog(
                        this,
                        "Título");

        if(titulo == null)
            return;

        String conteudo =
                JOptionPane.showInputDialog(
                        this,
                        "Conteúdo");

        if(conteudo == null)
            return;

        String arquivo =
                JOptionPane.showInputDialog(
                        this,
                        "Arquivo");

        if(arquivo == null)
            return;

        Material material =
                new Material(
                        app.idMsg++,
                        titulo,
                        conteudo,
                        app.getUsuarioLogado().getId(),
                        turma.getId(),
                        arquivo);

        app.mensagens().Enviar(material);

        mostrarMensagens();
    }

    private void criarAtividade(){

        String titulo =
                JOptionPane.showInputDialog(this, "Título");

        if(titulo == null)
            return;

        String conteudo =
                JOptionPane.showInputDialog(this, "Descrição");

        if(conteudo == null)
            return;

        String prazoTexto =
                JOptionPane.showInputDialog(this, "Prazo (AAAA-MM-DD)");

        if(prazoTexto == null) return;

        Atividade atividade =
                new Atividade(
                        app.idMsg++,
                        titulo, conteudo,
                        app.getUsuarioLogado().getId(),
                        turma.getId(), LocalDate.parse(prazoTexto));

        app.mensagens().Enviar(atividade);
        mostrarMensagens();
    }

    private void mostrarMembros(){

        conteudoPanel.removeAll();
        JButton matricularBtn = new JButton("Matricular Aluno");

        matricularBtn.addActionListener(
                e -> matricularAluno());

        conteudoPanel.add(matricularBtn);

        for(Matricula matricula :
                app.matriculas().listarParticipantes(turma.getId())){

            Usuario usuario = app.usuarios()
                            .buscarPorId(matricula.getUsuarioId());

            if(usuario != null){
                conteudoPanel.add(criarCardMembro(usuario));
            }
        }

        conteudoPanel.revalidate();
        conteudoPanel.repaint();
    }

    private JPanel criarCardMembro(Usuario usuario){

        JPanel card = new JPanel(new BorderLayout());
        card.setBorder(BorderFactory.createEtchedBorder());
        card.setBackground(Color.yellow);
        card.setPreferredSize(new Dimension(50,10));

        JLabel nome = new JLabel(usuario.getNome());
        double media = app.avaliacoes().calcularMediaAluno(usuario.getId());
        JLabel nota = new JLabel("Média: " + String.format("%.1f", media));

        card.add(nome, BorderLayout.CENTER);
        card.add(nota, BorderLayout.EAST);

        return card;
    }

    private void matricularAluno(){

        String texto =
                JOptionPane.showInputDialog(this, "Email do usuário:");

        if(texto == null) return;

        Usuario usuario = app.usuarios().buscarPorEmail(texto);

        if(usuario == null){
            JOptionPane.showMessageDialog(this, "Usuário não encontrado!");
            return;
        }

        app.matriculas()
                .matricular(usuario.getId(), turma.getId());
        mostrarMembros();
    }

    private void mostrarNotas(){

        conteudoPanel.removeAll();

        for(Mensagem mensagem : app.mensagens().listarMensagensTurma(turma.getId())){
            if(mensagem instanceof Atividade){
                JButton atividadeBtn = new JButton(mensagem.getTitulo());

                atividadeBtn.addActionListener(e -> corrigirAtividade((Atividade) mensagem));

                conteudoPanel.add(atividadeBtn);
            }
        }

        conteudoPanel.revalidate();
        conteudoPanel.repaint();
    }

    private void corrigirAtividade(Atividade atividade){
        conteudoPanel.removeAll();
        JLabel titulo = new JLabel("Atividade: " + atividade.getTitulo());
        conteudoPanel.add(titulo);
        for(Matricula matricula : app.matriculas().listarParticipantes(turma.getId())){
            Usuario aluno = app.usuarios().buscarPorId(matricula.getUsuarioId());
            if(aluno != null){
                conteudoPanel.add(criarCardNota(aluno, atividade));
            }
        }
        conteudoPanel.revalidate();
        conteudoPanel.repaint();
    }

    private JPanel criarCardNota(Usuario aluno, Atividade atividade){

        JPanel card = new JPanel(new BorderLayout());
        card.setBorder(BorderFactory.createEtchedBorder());

        JLabel nome = new JLabel(aluno.getNome());

        JButton notaBtn = new JButton("Lançar Nota");

        notaBtn.addActionListener(e -> {

            String texto = JOptionPane.showInputDialog(this, "Nota para " + aluno.getNome());

            if(texto == null)
                return;

            double nota = Double.parseDouble(texto);

            Avaliacao avaliacao = new Avaliacao(aluno.getId(), atividade.getId(), nota);
            app.avaliacoes().registrarNota(avaliacao);
            JOptionPane.showMessageDialog(this, "Nota registrada!");
        });

        card.add(nome, BorderLayout.CENTER);
        card.add(notaBtn, BorderLayout.EAST);

        return card;
    }

}