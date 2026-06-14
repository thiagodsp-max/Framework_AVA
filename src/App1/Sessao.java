package App1;

public class Sessao {

    private Long usuarioId;

    private Long turmaId;

    public boolean estaLogado() {
        return usuarioId != null;
    }

    public void logout() {
        usuarioId = null;
        turmaId = null;
    }

    // getters e setters
    public Long getUsuario() {
        return usuarioId;
    }

    public void setUsuario(Long usuario) {
        this.usuarioId = usuario;
    }

    public Long getTurmaAtual() {
        return turmaId;
    }

    public void setTurmaAtual(Long turmaAtual) {
        this.turmaId = turmaAtual;
    }

}