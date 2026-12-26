package poo.designpatterns.mediator;

public class TesteMediator {
    public static void main(String[] args){

        SalaChat sala = new SalaChat();

        Usuario joao = new Usuario("João", sala);
        Usuario maria = new Usuario("Maria", sala);
        Usuario pedro = new Usuario("Pedro", sala);

        sala.adicionarUsuario(joao);
        sala.adicionarUsuario(maria);
        sala.adicionarUsuario(pedro);

        joao.enviarMensagem("oi eu sou o João");
        maria.enviarMensagem("Oi Joao eu sou a Maria");
        pedro.enviarMensagem("Oi pessoal tudo bem ? Eu sou o Pedro");
    }
}
