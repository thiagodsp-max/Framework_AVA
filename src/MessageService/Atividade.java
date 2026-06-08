package MessageService;

import java.time.LocalDate;

public class Atividade extends Mensagem {

    private LocalDate prazo;

    public Atividade(Long id, String titulo, String conteudo, Long remetenteId, Long turmaId, LocalDate prazo){
        super(id, titulo, conteudo, remetenteId, turmaId);
        this.prazo = prazo;
    }

    public LocalDate getPrazo() {
        return prazo;
    }

    public void setPrazo(LocalDate prazo) {
        this.prazo = prazo;
    }
}