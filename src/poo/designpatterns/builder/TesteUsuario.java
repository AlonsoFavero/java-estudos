package poo.designpatterns.builder;

public class TesteUsuario {
    public static void main(String[] args){

        UsuarioBuilder usuarioBuilder = new UsuarioBuilder();

        usuarioBuilder.nome("Alonso");
        usuarioBuilder.email("alonso@email.com");
        usuarioBuilder.idade(25);
        usuarioBuilder.telefone("1199999999");
        usuarioBuilder.endereco("São Paulo");

        Usuario usuario = usuarioBuilder.build();
        System.out.println(usuario.getNome());
    }
}
