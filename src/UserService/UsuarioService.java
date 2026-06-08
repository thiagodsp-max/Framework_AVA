package UserService;

import java.util.List;

public class UsuarioService
        implements IUsuario {

    private List<Usuario> usuarios;

    @Override
    public Usuario buscarPorId(Long id){

        for(Usuario u : usuarios){

            if(u.getId().equals(id)){
                return u;
            }

        }

        return null;
    }

    public Usuario buscarPorEmail(String email){
        for(Usuario u: usuarios){
            if(u.getEmail().equals(email)){
                return u;
            }
        }
        return null;
    }

    @Override
    public List<Usuario> listarUsuarios(){
        return usuarios;
    }

}
