package poo.designpatterns.servicelayer;

import java.util.ArrayList;
import java.util.List;

public class UsuarioRepository {

    List<Usuario> usuarios = new ArrayList<>();

    void salvar(Usuario usuario){

        usuarios.add(usuario);
    }

    public List<Usuario> listarTodos(){

        return usuarios;
    }
}
