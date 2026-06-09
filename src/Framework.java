import ClassService.*;
import MessageService.*;
import TestService.*;
import UserService.*;

public abstract class Framework {
    protected IUsuario usuarios;

    protected ITurma turmas;

    protected IMensagem mensagens;

    protected IAvaliacao avaliacoes;

    //Construtor de classe inicializa as variáveis
    public Framework(IUsuario usuarios, ITurma turmas, IMensagem mensagens, IAvaliacao avaliacoes){
        this.usuarios = usuarios;
        this.turmas = turmas;
        this.mensagens = mensagens;
        this.avaliacoes = avaliacoes;
    }

    //Template Method
    public final void iniciarAVA(){

        carregarUsuarios();

        carregarTurmas();

        carregarMensagens();

        carregarAvaliacoes();

        executar();

    }

    //Inversão de Controle??

    protected abstract void carregarUsuarios();

    protected abstract void carregarTurmas();

    protected abstract void carregarMensagens();

    protected abstract void carregarAvaliacoes();

    protected abstract void executar();
}