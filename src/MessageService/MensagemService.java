package MessageService;

import java.util.ArrayList;
import java.util.List;

public class MensagemService implements IMensagem {

    private List<Mensagem> mensagens;

    public MensagemService(){
        this.mensagens = new ArrayList<>();
    }

    @Override
    public void Enviar(Mensagem mensagem){
        mensagens.add(mensagem);
    }

    @Override
    public List<Mensagem> ListarNotificacao(){
        return mensagens;
    }

}