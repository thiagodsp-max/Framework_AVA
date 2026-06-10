package ClassService;

import MessageService.Mensagem;

import java.util.ArrayList;
import java.util.Collections;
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

    public List<Matricula> listarParticipantes(Long turmaId){
        List<Matricula> Filtro = new ArrayList<>();
        for (Matricula x : matriculas) {
            if (x.getTurmaId() != null && x.getTurmaId().equals(turmaId)) {
                // 4. Se for igual, adiciona na lista de resultados
                Filtro.add(x);
            }
        }
        return Filtro;
    }

    public List<Matricula> listarTurmasUsuario(Long usuarioId){
        List<Matricula> Filtro = new ArrayList<>();
        for (Matricula x : matriculas) {
            if (x.getUsuarioId() != null && x.getUsuarioId().equals(usuarioId)) {
                // 4. Se for igual, adiciona na lista de resultados
                Filtro.add(x);
            }
        }
        return Filtro;
    }

    public boolean estaMatriculado(Long usuarioId, Long turmaId){
        for(Matricula m : matriculas){
            if(m.getUsuarioId().equals(usuarioId)
                    &&
                    m.getTurmaId().equals(turmaId)){
                return true;
            }
        }
        return false;
    }
}
