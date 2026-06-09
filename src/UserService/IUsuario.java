package UserService;

import java.util.List;

//Interface integração com os demais Componentes
//Contrato de Acesso- Provider dos Microserviços

public interface IUsuario {

    Usuario buscarPorId(Long id);

    Usuario buscarPorEmail(String email);

    List<Usuario> listarUsuarios();

    void salvarUsuario(Usuario usuario);
}
