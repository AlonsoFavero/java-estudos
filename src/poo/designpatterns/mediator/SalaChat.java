package poo.designpatterns.mediator;

import java.util.ArrayList;
import java.util.List;

public class SalaChat implements Mediador{

    private List<Usuario> usuarios = new ArrayList<>();

    public void adicionarUsuario(Usuario usuario) {
        usuarios.add(usuario);
    }

    @Override
    public void enviarMensagem(String mensagem, Usuario usuario) {
        for (Usuario destinatario : usuarios) {

            if (destinatario != usuario) {

                destinatario.receberMensagem(mensagem);
            }
        }

    }
}
