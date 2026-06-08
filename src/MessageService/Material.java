package MessageService;

public class Material extends Mensagem {

    private String arquivo;

    public Material(Long id, String titulo, String conteudo, Long remetenteId, Long turmaId, String arquivo){
        super(id, titulo, conteudo, remetenteId, turmaId);
        this.arquivo = arquivo;
    }

    public String getArquivo() {
        return arquivo;
    }

    public void setArquivo(String arquivo) {
        this.arquivo = arquivo;
    }
}