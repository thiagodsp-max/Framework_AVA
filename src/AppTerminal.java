import java.util.List;
import java.util.Scanner;
import ClassService.*;
import MessageService.*;
import TestService.*;
import UserService.*;

public class AppTerminal extends Framework {

    private Long idUser;
    private Long idRoom;
    private Scanner scan;
    private Cadastro cadastro;
    private MatriculaService matriculas;
    private Sessao sessao;

    public AppTerminal(
            IUsuario usuarios,
            ITurma turmas,
            IMensagem mensagens,
            IAvaliacao avaliacoes){

        super(usuarios, turmas, mensagens, avaliacoes);

        this.sessao= new Sessao();
        this.cadastro = new Cadastro(usuarios);
        this.matriculas= new MatriculaService();
        this.scan = new Scanner(System.in);
        this.idUser=1L;
        this.idRoom=1L;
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
            System.out.println("1 - Entrar");
            System.out.println("2 - Turmas");
            System.out.println("3 - Mensagens");
            System.out.println("4 - Avaliações");
            System.out.println("0 - Sair");

            int opcao = scan.nextInt();
            switch(opcao){
                case 1:
                    menuUsuario();
                    break;

                case 2:
                    menuTurmas();
                    break;

                case 3:
                    menuMensagens();
                    break;

                case 4:
                    menuAvaliacoes();
                    break;

                case 0:
                    rodando = false;
                    break;
            }
        }
    }

    //Menus para o Módulo de Usuário
    private void menuUsuario(){
        boolean voltar = false;

        while(!voltar){
            System.out.println("\n=== USUÁRIO ===");
            System.out.println("1 - Login");
            System.out.println("2 - Cadastro");
            System.out.println("3 - Logout");
            System.out.println("0 - Voltar");

            int opcao = scan.nextInt();

            switch(opcao){
                case 1:
                    menuLogin();
                    break;

                case 2:
                    menuSignin();
                    break;

                case 3:
                    menuLogout();
                    break;

                case 0:
                    voltar = true;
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

        Usuario usuario = cadastro.cadastrar(idUser,name,email,senha,tipo);

        if(usuario != null){
            sessao.setUsuario(usuario.getId());
            System.out.println("Cadastro validado!");
            idUser++;
        }
        else{
            System.out.println("Cadastro invalidado!!");
        }
    }

    private void menuLogin(){

        scan.nextLine();

        System.out.print("Email: ");
        String email = scan.nextLine();

        System.out.print("Senha: ");
        String senha = scan.nextLine();

        Usuario usuario = cadastro.login(email, senha);

        if(usuario != null){
            sessao.setUsuario(usuario.getId());
            System.out.println("Login realizado!");
        }
        else{
            System.out.println("Usuário inválido!");
        }
    }

    private void menuLogout(){
        if(!sessao.estaLogado()){
            System.out.println("Nenhum usuário logado.");
            return;
        }
        sessao.logout();
        System.out.println("Logout realizado!");
    }

    //Menus para o Módulo de Turmas
    private void menuTurmas(){
        if(!sessao.estaLogado()){
            System.out.println("Faça login primeiro!");
            return;
        }

        boolean voltar = false;

        while(!voltar){
            System.out.println("\n=== TURMAS ===");
            System.out.println("1 - Buscar Turmas");
            System.out.println("2 - Criar Turmas");
            System.out.println("3 - Minhas Turmas");
            System.out.println("0 - Voltar");

            int opcao = scan.nextInt();

            switch(opcao){
                case 1:
                    menuBuscarTurma();
                    break;

                case 2:
                    menuCriarTurma();
                    break;

                case 3:
                    menuVerTurma();
                    break;

                case 0:
                    voltar = true;
                    break;
            }
        }
    }

    private void menuBuscarTurma(){
        System.out.println("\nTurmas:");

        for(Turma turma : turmas.listarTurmas()){
            System.out.println(turma.getId() + " - " + turma.getNome());
        }

        System.out.print("\nDigite o ID da turma: ");

        Long id = scan.nextLong();

        Turma turma = turmas.buscarTurma(id);

        if(turma != null){
            sessao.setTurmaAtual(turma.getId());
            System.out.println("Turma aberta: " + turma.getNome());
        }

        if(turma != null){
            sessao.setTurmaAtual(turma.getId());
            menuSala(turma);
        }

    }
    private void menuCriarTurma(){

        Usuario usuario = usuarios.buscarPorId(sessao.getUsuario());

        if(!usuario.getTipo()
                .equalsIgnoreCase("Professor")){

            System.out.println("Somente professores podem criar turmas.");
            return;
        }

        scan.nextLine();

        System.out.print("Nome da turma: ");
        String nome = scan.nextLine();
        System.out.print("Descrição: ");
        String descricao = scan.nextLine();

        Turma turma = turmas.criarTurma(idRoom,nome,descricao);
        System.out.println("Turma criada com sucesso!");
        idRoom++;
    }

    private void menuVerTurma(){
        Usuario usuario = usuarios.buscarPorId(sessao.getUsuario());

        for(Matricula matricula : matriculas.listarTurmasUsuario(usuario.getId())){
            Turma classe=turmas.buscarTurma(matricula.getTurmaId());
            System.out.println(classe.getId() + " - " + classe.getNome() + ": matriculado como " + usuario.getTipo());
        }
    }

    //Menus voltados ESPECIFICAMENTE PARA AS TURMAS
    private void menuSala(Turma turma){

        boolean voltar = false;

        while(!voltar){
            System.out.println("\n=== " + turma.getNome() + " ===");

            System.out.println("1 - Mensagens");
            System.out.println("2 - Membros");
            System.out.println("3 - Matricular");
            System.out.println("0 - Sair da Turma");
            int opcao = scan.nextInt();

            switch(opcao){
                case 1:
                    menuMensagens(turma.getId());
                    break;

                case 2:
                    menuMembrosTurma();
                    break;

                case 3:
                    menuMatricular();
                    break;

                case 0:
                    sessao.setTurmaAtual(null);
                    voltar = true;
                    break;
            }
        }
    }

    private void menuMensagens(Long turmaId){
        //Long turmaId = sessao.getTurmaAtual();

        for(Mensagem mensagem : mensagens.listarMensagensTurma(turmaId)){
            System.out.println(mensagem.getTitulo());
        }
    }

    private void menuMatricular(){
        Long turmaId = sessao.getTurmaAtual();
        Long usuarioId = sessao.getUsuario();

        if(!matriculas.estaMatriculado(turmaId,usuarioId)){
            System.out.println("Você será matriculado nessa turma");
            matriculas.matricular(turmaId,usuarioId);
        }else {
            System.out.println("Você já faz parte desta turma!!");
        }
    }

    private void menuMembrosTurma(){
        Long turmaId = sessao.getTurmaAtual();
        List<Matricula> participantes = matriculas.listarParticipantes(turmaId);

        System.out.println("\n=== MEMBROS ===");
        if(participantes.isEmpty()){
            System.out.println("Nenhum participante.");
            return;
        }

        for(Matricula matricula : participantes){
            Usuario usuario = usuarios.buscarPorId(matricula.getUsuarioId());
            if(usuario != null){
                System.out.println(usuario.getNome() + " (" + usuario.getTipo() + ")");
            }
        }
    }

    //
    private void menuMensagens(){
        if(!sessao.estaLogado()){
            System.out.println("Faça login primeiro!");
            return;
        }
        System.out.println("\nMensagens Gerais:");

        for(Mensagem mensagem : mensagens.ListarNotificacao()){
            System.out.println(mensagem.getTitulo());
        }

    }

    private void menuAvaliacoes(){
        if(!sessao.estaLogado()){
            System.out.println("Faça login primeiro!");
            return;
        }

        for(Avaliacao avaliacao :
                avaliacoes.listarAvaliacoesAluno(sessao.getUsuario())){

            System.out.println(avaliacao.getNota());
        }

    }

}