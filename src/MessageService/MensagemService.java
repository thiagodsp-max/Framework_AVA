package MessageService;

import java.util.ArrayList;
import java.util.List;

public class MensagemService implements IMensagem {

    private List<Mensagem> mensagens;

    public MensagemService(){
        this.mensagens = new ArrayList<>();
    }

    //public Mensagem escreverMensagem() {
        //new
    //}

    @Override
    public void Enviar(Mensagem mensagem){
        mensagens.add(mensagem);
    }

    //Expondo tudo
    @Override
    public List<Mensagem> ListarNotificacao(){
        return mensagens;
    }

    //Filtrando somente o necessário
    public List<Mensagem> listarMensagensTurma(Long turmaId){
        List<Mensagem> Filtro = new ArrayList<>();
        for (Mensagem mensagem : mensagens) {
            if (mensagem.getTurmaId() != null && mensagem.getTurmaId().equals(turmaId)) {
                Filtro.add(mensagem);
            }
        }
        return Filtro;
    }

}