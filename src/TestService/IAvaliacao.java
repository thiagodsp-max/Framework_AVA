package TestService;

import java.util.List;

public interface IAvaliacao {

    void registrarNota(Avaliacao avaliacao);

    List<Avaliacao> listarAvaliacoes();

    double calcularMedia(Long atividadeId);

    double calcularMediaAluno(Long usuarioId);

    List<Avaliacao> listarAvaliacoesAluno(Long usuarioId);

}
