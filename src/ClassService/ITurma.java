package ClassService;

import java.util.List;

public interface ITurma {
    //Os métodos aqui representam a comunicação entre os módulos, e permite tranferir
    //os dados para eles, preservando sua independência como Microserviço

    List<Turma> listarTurmas();

    Turma buscarTurma(Long id);

    Turma criarTurma(Long id, String nome, String descricao);

}
