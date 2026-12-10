package poo.solid;

public class TesteBancoDados {
    public static void main(String[] args){

        BancoDados mysql = new BancoDadosMySQL();
        UsuarioService usuarioMySQL = new UsuarioService(mysql);
        usuarioMySQL.salvarUsuario("Alonso");

        BancoDados postgresql = new BancoDadosPostgreSQL();
        UsuarioService usuarioPostgreSQL = new UsuarioService(postgresql);
        usuarioPostgreSQL.salvarUsuario("Alonso");
    }
}
