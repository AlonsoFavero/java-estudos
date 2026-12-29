package poo.designpatterns.servicelayer;

public class TesteUsuarioService {
    public static void main(String[] args){

        UsuarioRepository usuarioRepository = new UsuarioRepository();
        UsuarioService usuarioService = new UsuarioService(usuarioRepository);

        Usuario usuario = new Usuario("Calor", "@Carlos.com");
        Usuario usuario2 = new Usuario("Lucas", "@Lucas.com");

        usuarioService.cadastrar(usuario);
        usuarioService.cadastrar(usuario2);

        for (Usuario item : usuarioService.listarUsuario()) {
            System.out.println(item);
        }

    }
}
