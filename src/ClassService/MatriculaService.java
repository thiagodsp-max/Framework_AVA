package ClassService;

import java.util.ArrayList;
import java.util.List;

public class MatriculaService {

    private List<Matricula> matriculas;

    public MatriculaService() {
        this.matriculas = new ArrayList<>();
    }

    public void matricular(Long usuarioId, Long turmaId){
        //Permite adicioanr novos alunos na Sala, enquanto preserva
        //o Módulo de Turmas Independente
        for(Matricula m : matriculas){
            if(m.getUsuarioId().equals(usuarioId)
                    &&
                    m.getTurmaId().equals(turmaId)){

                return;
            }
        }

        matriculas.add( new Matricula(usuarioId, turmaId) );
    }

    public void sairmatricula(Long usuarioId, Long turmaId){
        //O usuário pode sair da sala depois
        ;
    }

    //public List<Long> listarParticipantes(Long turmaId);

}
