package TestService;

import java.util.ArrayList;
import java.util.List;

public class AvaliacaoService implements IAvaliacao {

    private List<Avaliacao> avaliacoes;

    public AvaliacaoService(){
        this.avaliacoes = new ArrayList<>();
    }

    @Override
    public void registrarNota(Avaliacao avaliacao){
        avaliacoes.add(avaliacao);

    }

    @Override
    public List<Avaliacao> listarAvaliacoes(){
        return avaliacoes;

    }

    @Override
    public double calcularMedia(Long atividadeId){
        double soma = 0;
        int quantidade = 0;

        for(Avaliacao avaliacao : avaliacoes){
            if(avaliacao.getAtividadeId().equals(atividadeId)){
                soma += avaliacao.getNota();
                quantidade++;
            }
        }

        if(quantidade == 0){
            return 0;
        }

        return soma / quantidade;
    }

    public double calcularMediaAluno(
            Long usuarioId){

        double soma = 0;

        int quantidade = 0;

        for(Avaliacao avaliacao
                : listarAvaliacoes()){

            if(avaliacao
                    .getUsuarioId()
                    .equals(usuarioId)){

                soma += avaliacao.getNota();

                quantidade++;

            }
        }

        if(quantidade == 0){

            return 0;

        }

        return soma / quantidade;
    }

    public List<Avaliacao>
    listarAvaliacoesAluno(
            Long usuarioId){

        List<Avaliacao> resultado =
                new ArrayList<>();

        for(Avaliacao avaliacao
                : avaliacoes){

            if(avaliacao
                    .getUsuarioId()
                    .equals(usuarioId)){

                resultado.add(avaliacao);

            }
        }

        return resultado;
    }

}
