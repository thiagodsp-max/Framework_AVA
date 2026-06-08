package ClassService;

public class Turma {
    private Long id;
    private String nome;
    private String descricao;

    public Turma(Long id, String title, String info){
        this.id=id;
        this.nome=title;
        this.descricao=info;
    }

    //getters e setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String info) {
        this.descricao = info;
    }
}
