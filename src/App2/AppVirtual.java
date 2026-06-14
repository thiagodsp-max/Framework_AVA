package App2;

import Central.Framework;

import ClassService.*;
import MessageService.*;
import TestService.*;
import UserService.*;

public class AppVirtual extends Framework {
    private Usuario conta;
    protected Long idUser;
    protected Long idRoom;
    protected Long idMsg;
    private MatriculaService matriculas;
    public AppVirtual(
            IUsuario usuarios,
            ITurma turmas,
            IMensagem mensagens,
            IAvaliacao avaliacoes) {

        super(usuarios, turmas, mensagens, avaliacoes);
        this.matriculas=new MatriculaService();
    }

    // MÉTODOS PARA REGISTRAR AS CONTAS LOGADAS NO SISTEMA
    public Usuario getUsuarioLogado() {
        return conta;
    }

    public void setUsuarioLogado(Usuario usuarioLogado) {
        this.conta = usuarioLogado;
    }

    public boolean estaLogado() {
        return this.conta != null;
    }

    //Implementando Métodos Abstratos
    @Override
    protected void executar() {
        Dashboard tela= new Dashboard(this);
        tela.setVisible(true);
    }

    @Override
    protected void carregarUsuarios() {}

    @Override
    protected void carregarTurmas() {}

    @Override
    protected void carregarMensagens() {}

    @Override
    protected void carregarAvaliacoes() {}

    public IUsuario usuarios(){
        return getUsuarios();
    }

    public ITurma turmas(){
        return getTurmas();
    }

    public IMensagem mensagens(){
        return getMensagens();
    }

    public IAvaliacao avaliacoes(){
        return getAvaliacoes();
    }

    public MatriculaService matriculas(){
        return matriculas;
    }

}
