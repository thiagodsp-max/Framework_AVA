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

        Usuario novoUsuario =
                new Usuario(
                        id,
                        nome,
                        email,
                        senha,
                        tipo
                );

        // salvar usando o serviço

        return novoUsuario;
    }

    public boolean login(
            String email,
            String senha){

        for(Usuario usuario :
                usuarioService.listarUsuarios()){

            if(usuario.getEmail().equals(email)
                    &&
                    usuario.getSenha().equals(senha)){

                return true;
            }
        }

        return false;
    }

    public void logout(){

        System.out.println(
                "Usuário desconectado."
        );

    }

}
