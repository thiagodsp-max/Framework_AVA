package UserService;

import java.util.List;

//Interface integração com os demais Componentes
//Contrato de Acesso- Provider dos Microserviços

public interface IUsuario {
    //Os métodos aqui representam a comunicação entre os módulos, e permite tranferir
    //os dados para eles, preservando sua independência como Microserviço

    Usuario buscarPorId(Long id);

    Usuario buscarPorEmail(String email);

    List<Usuario> listarUsuarios();
}
