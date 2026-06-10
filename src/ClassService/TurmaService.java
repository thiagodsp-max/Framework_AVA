package ClassService;

import UserService.Usuario;

import java.util.ArrayList;
import java.util.List;

public class TurmaService implements ITurma{
    //Implementação dos Métodos da Interface

    //Como Turma representa as Salas/Disciplinas, então ela
    //precisa registrar Mensagens e os

    private List<Turma> salas;

    public TurmaService(){
        salas=new ArrayList<>();
    }

    public Turma criarTurma(Long id, String nome, String descricao){
        Turma aula=new Turma(id,nome,descricao);
        salas.add(aula);
        return aula;
    }

    public List<Turma> listarTurmas(){
        return salas;
    }

    @Override
    public Turma buscarTurma(Long id) {
        for(Turma t: salas){
            if(t.getId().equals(id)){
                return t;
            }
        }
        return null;
    }

}
