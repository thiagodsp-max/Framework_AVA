package TestService;

public class Avaliacao {

    private Long id;

    private Long usuarioId;

    private Long atividadeId;

    private double nota;

    public Avaliacao(Long usuarioId, Long atividadeId, double nota){
        this.usuarioId = usuarioId;
        this.atividadeId = atividadeId;
        this.nota = nota;
    }

    public Long getId() {
        return id;
    }

    public Long getUsuarioId() {
        return usuarioId;
    }

    public Long getAtividadeId() {
        return atividadeId;
    }

    public double getNota() {
        return nota;
    }

}