package poo.designpatterns.servicelayer;

import java.util.List;

public class UsuarioService {

    private UsuarioRepository usuarioRepository;

    public UsuarioService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    void cadastrar(Usuario usuario){

        usuarioRepository.salvar(usuario);
    }

    public List<Usuario> listarUsuario(){

      return  usuarioRepository.listarTodos();
    }
}

