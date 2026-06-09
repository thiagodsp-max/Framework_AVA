package UserService;

public class Cadastro {

    private IUsuario usuarioService;

    public Cadastro(IUsuario usuarioService){
        this.usuarioService = usuarioService;
    }

    public Usuario cadastrar(
            Long id,
            String nome,
            String email,
            String senha,
            String tipo){

        Usuario novoUsuario = new Usuario(id, nome, email, senha, tipo);

        usuarioService.salvarUsuario(novoUsuario);

        return novoUsuario;
    }

    public Usuario login(
            String email,
            String senha){

        for(Usuario usuario :
                usuarioService.listarUsuarios()){

            if(usuario.getEmail().equals(email)
                    &&
                    usuario.getSenha().equals(senha)){

                return usuario;
            }
        }

        return null;
    }

    public void logout(){

        System.out.println(
                "Usuário desconectado."
        );

    }

}
