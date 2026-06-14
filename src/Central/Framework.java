package Central;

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
        carregarUsuarios(); //Indicar o uso do módulo

        carregarTurmas(); //Indicar o uso do módulo

        carregarMensagens(); //Indicar o uso do módulo

        carregarAvaliacoes(); //Indicar o uso do módulo

        executar(); //Hotspot para a Aplicação definir a execução dos módulos
    }

    protected abstract void executar();

    protected abstract void carregarUsuarios();

    protected abstract void carregarTurmas();

    protected abstract void carregarMensagens();

    protected abstract void carregarAvaliacoes();

    protected IUsuario getUsuarios(){
        return usuarios;
    }

    protected ITurma getTurmas(){
        return turmas;
    }

    protected IMensagem getMensagens(){
        return mensagens;
    }

    protected IAvaliacao getAvaliacoes(){
        return avaliacoes;
    }

}