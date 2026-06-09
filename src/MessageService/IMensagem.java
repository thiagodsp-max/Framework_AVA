package MessageService;

import java.util.List;

public interface IMensagem {
    void Enviar(Mensagem mensagem);
    List<Mensagem> ListarNotificacao();

    List<Mensagem> listarMensagensTurma(Long turmaId);
}
