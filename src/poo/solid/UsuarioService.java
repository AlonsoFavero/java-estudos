package poo.solid;

public class UsuarioService {

    private BancoDados bancoDados;

    public UsuarioService(BancoDados bancoDados) {
        this.bancoDados = bancoDados;
    }

    public void salvarUsuario(String nome){

         bancoDados.salvar(nome);
    }
}
