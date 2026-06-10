package MessageService;

import java.util.List;

public interface IMensagem {

    //Mensagem escreverMensagem();
    void Enviar(Mensagem mensagem);
    List<Mensagem> ListarNotificacao();

    List<Mensagem> listarMensagensTurma(Long turmaId);
}
