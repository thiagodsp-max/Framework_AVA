package ClassService;

public class Matricula {
    //Determina os professores e alunos desta classe
    private Long usuarioId;

    private Long turmaId;

    private String papel;

    public Matricula(Long usuarioId, Long turmaId){
        this.usuarioId = usuarioId;
        this.turmaId = turmaId;
    }

    public Long getUsuarioId() {
        return usuarioId;
    }

    public Long getTurmaId() {
        return turmaId;
    }

}
