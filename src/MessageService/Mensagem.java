package MessageService;

public abstract class Mensagem {
    private Long id;
    private String titulo;
    private String conteudo;
    private Long remetenteId;
    private Long turmaId;

    //Método de enviar mensagem
    public Mensagem(Long id,String title,String conteudo,Long user,Long room){
        this.id=id;
        this.titulo=title;
        this.conteudo=conteudo;
        this.remetenteId=user;
        this.turmaId=room;
    }

    //getters e setters
    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }
    public String getTitulo() {
        return titulo;
    }
    public void setTitulo(String title) {
        this.titulo = title;
    }
    public String getConteudo() {
        return conteudo;
    }
    public void setConteudo(String descricao) {
        this.conteudo = descricao;
    }

    public Long getRemetenteId() {
        return remetenteId;
    }

    public Long getTurmaId() {
        return turmaId;
    }
}
