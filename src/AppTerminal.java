import java.util.Scanner;
import ClassService.*;
import MessageService.*;
import TestService.*;
import UserService.*;

public class AppTerminal extends Framework {

    private Long id;
    private Scanner scan;
    private Cadastro cadastro;
    private Sessao sessao;

    public AppTerminal(
            IUsuario usuarios,
            ITurma turmas,
            IMensagem mensagens,
            IAvaliacao avaliacoes){

        super(
                usuarios,
                turmas,
                mensagens,
                avaliacoes);

        this.sessao= new Sessao();
        this.cadastro = new Cadastro(usuarios);
        this.scan = new Scanner(System.in);
        this.id=1L;
    }

    @Override
    protected void carregarUsuarios() {
        System.out.println("Usuários carregados.");
    }

    @Override
    protected void carregarTurmas() {
        System.out.println("Turmas carregadas.");
    }

    @Override
    protected void carregarMensagens() {
        System.out.println("Mensagens carregadas.");
    }

    @Override
    protected void carregarAvaliacoes() {
        System.out.println("Avaliações carregadas.");
    }

    @Override
    protected void executar() {

        boolean rodando = true;

        while(rodando){

            System.out.println("\n=== FRAMEWORK AVA ===");
            System.out.println("1 - Login");
            System.out.println("2 - Cadastro");
            System.out.println("3 - Turmas");
            System.out.println("4 - Mensagens");
            System.out.println("5 - Avaliações");
            System.out.println("0 - Sair");

            int opcao = scan.nextInt();

            switch(opcao){

                case 1:
                    menuLogin();
                    break;

                case 2:
                    menuSignin();
                    break;

                case 3:
                    menuTurmas();
                    break;

                case 4:
                    menuMensagens();
                    break;

                case 5:
                    menuAvaliacoes();
                    break;

                case 0:
                    rodando = false;
                    break;
            }
        }
    }

    private void menuSignin(){

        scan.nextLine();

        System.out.print("Nome: ");
        String name = scan.nextLine();

        System.out.print("Email: ");
        String email = scan.nextLine();

        System.out.print("Senha: ");
        String senha = scan.nextLine();

        System.out.print("Aluno ou Professor: ");
        String tipo = scan.nextLine();

        Usuario usuario =
                cadastro.cadastrar(id,name,email,senha,tipo);

        if(usuario != null){

            sessao.setUsuario(
                    usuario.getId());

            System.out.println(
                    "Cadastro validado!");

            id++;

        }
        else{

            System.out.println(
                    "Cadastro invalidado!!");

        }

    }

    private void menuLogin(){

        scan.nextLine();

        System.out.print("Email: ");
        String email = scan.nextLine();

        System.out.print("Senha: ");
        String senha = scan.nextLine();

        Usuario usuario =
                cadastro.login(email, senha);

        if(usuario != null){

            sessao.setUsuario(
                    usuario.getId());

            System.out.println(
                    "Login realizado!");

        }
        else{

            System.out.println(
                    "Usuário inválido!");

        }

    }

    private void menuTurmas(){
        if(!sessao.estaLogado()){

            System.out.println(
                    "Faça login primeiro!");

            return;
        }

        System.out.println("\nTurmas:");

        for(Turma turma
                : turmas.listarTurmas()){

            System.out.println(
                    turma.getId()
                            + " - "
                            + turma.getNome());
        }

        System.out.print(
                "\nDigite o ID da turma: ");

        Long id = scan.nextLong();

        Turma turma =
                turmas.buscarTurma(id);

        if(turma != null){

            sessao.setTurmaAtual(
                    turma.getId());

            System.out.println(
                    "Turma aberta: "
                            + turma.getNome());
        }

    }

    private void menuMensagens(){
        if(!sessao.estaLogado()){

            System.out.println(
                    "Faça login primeiro!");

            return;
        }

        System.out.println(
                "\nMensagens:");

        for(Mensagem mensagem :
                mensagens.listarMensagensTurma(
                        sessao.getTurmaAtual())){

            System.out.println(
                    mensagem.getTitulo());

        }

    }

    private void menuAvaliacoes(){
        if(!sessao.estaLogado()){

            System.out.println(
                    "Faça login primeiro!");

            return;
        }

        for(Avaliacao avaliacao :
                avaliacoes
                        .listarAvaliacoesAluno(
                                sessao.getUsuario())){

            System.out.println(
                    avaliacao.getNota());

        }

    }

}